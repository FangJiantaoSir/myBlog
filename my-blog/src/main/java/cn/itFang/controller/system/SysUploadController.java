package cn.itFang.controller.system;

import cn.itFang.config.MinioConfig;
import common.Result;
import common.ResultCodeEnum;
import common.exception.BusinessException;
import io.minio.BucketExistsArgs;
import io.minio.MakeBucketArgs;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/admin/upload")
@Tag(name = "SysUploadController", description = "文件上传")
@Slf4j
@RequiredArgsConstructor
public class SysUploadController {

    private final MinioClient minioClient;
    private final MinioConfig minioConfig;

    @PostMapping("/image")
    @Operation(summary = "上传图片")
    public Result uploadImage(@RequestParam("file") MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new BusinessException(ResultCodeEnum.PARAM_MISS);
        }
        String contentType = file.getContentType();
        if (contentType == null || !contentType.startsWith("image/")) {
            throw new BusinessException(ResultCodeEnum.PARAM_FORMAT_ERROR);
        }
        long maxSize = 2 * 1024 * 1024;
        if (file.getSize() > maxSize) {
            throw new BusinessException(ResultCodeEnum.PARAM_FORMAT_ERROR);
        }

        try {
            String bucketName = minioConfig.getBucketName();

            boolean found = minioClient.bucketExists(
                    BucketExistsArgs.builder().bucket(bucketName).build());
            if (!found) {
                minioClient.makeBucket(
                        MakeBucketArgs.builder().bucket(bucketName).build());
            }

            String originalFilename = file.getOriginalFilename();
            String ext = "";
            if (originalFilename != null && originalFilename.lastIndexOf(".") != -1) {
                ext = originalFilename.substring(originalFilename.lastIndexOf("."));
            }
            String objectName = "images/" + UUID.randomUUID() + ext;

            minioClient.putObject(
                    PutObjectArgs.builder()
                            .bucket(bucketName)
                            .object(objectName)
                            .stream(file.getInputStream(), file.getSize(), -1)
                            .contentType(contentType)
                            .build());

            String url = minioConfig.getEndpointUrl() + "/" + bucketName + "/" + objectName;

            Map<String, String> data = new HashMap<>();
            data.put("url", url);
            return Result.build(data, ResultCodeEnum.SUCCESS);
        } catch (Exception e) {
            log.error("图片上传失败", e);
            throw new BusinessException(ResultCodeEnum.FILE_UPLOAD_ERROR);
        }
    }
}
