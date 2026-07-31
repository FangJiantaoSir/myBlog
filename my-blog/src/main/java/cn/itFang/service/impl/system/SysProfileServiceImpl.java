package cn.itFang.service.impl.system;

import cn.itFang.config.MinioConfig;
import cn.itFang.mapper.user.SysUserMapper;
import cn.itFang.mapper.user.SysUserRoleMapper;
import cn.itFang.service.system.SysProfileService;
import io.minio.BucketExistsArgs;
import io.minio.MakeBucketArgs;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import common.ResultCodeEnum;
import common.exception.BusinessException;
import dto.system.SysUserDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import pojo.system.SysUser;
import vo.system.SysUserVo;

import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Slf4j
public class SysProfileServiceImpl implements SysProfileService {

    @Autowired
    private SysUserMapper sysUserMapper;
    @Autowired
    private SysUserRoleMapper sysUserRoleMapper;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;
    @Autowired
    private MinioClient minioClient;
    @Autowired
    private MinioConfig minioConfig;

    @Override
    @Cacheable(cacheNames = "user", key = "#id")
    public SysUserVo getProfile(Long id) {
        SysUserVo profile = sysUserMapper.getProfile(id);
        if (profile != null) {
            List<Long> roleIdList = sysUserRoleMapper.findRoleIdByUserId(id);
            List<String> roleNames = roleIdList.stream()
                    .map(roleId -> sysUserRoleMapper.findRoleNameByRoleId(roleId))
                    .filter(Objects::nonNull)
                    .collect(Collectors.toList());
            profile.setRoleNames(roleNames);
        }
        return profile;
    }

    /**
     * 修改个人信息
     * 更新数据库 → 删除缓存，下次查询自动刷新
     * beforeInvocation=true：先删缓存，规避并发读写脏数据
     */
    @Override
    @CacheEvict(cacheNames = "user", key = "#userId", beforeInvocation = true)
    public void updateProfile(SysUserDto sysUserDto, Long userId) {
        SysUser sysUser = new SysUser();
        BeanUtils.copyProperties(sysUserDto, sysUser);
        sysUser.setId(userId);
        int i = sysUserMapper.updateProfile(sysUser);
        if (i <= 0)
            throw new BusinessException(ResultCodeEnum.DB_OPERATE_ERROR);

        log.info("更新用户信息成功，{} ", sysUser);
    }

    @Override
    public void updatePassword(Long userId, String oldPassword, String newPassword) {
        // 参数校验
        if (!StringUtils.hasText(oldPassword) || !StringUtils.hasText(newPassword)) {
            throw new BusinessException(ResultCodeEnum.PARAM_MISS);
        }
        if (oldPassword.equals(newPassword)) {
            throw new BusinessException(ResultCodeEnum.DATA_VALID_FAIL);
        }

        // 1. 查询数据库中的当前密码（BCrypt 加密后的密文）
        String dbPassword = sysUserMapper.selectPasswordById(userId);
        if (!StringUtils.hasText(dbPassword)) {
            throw new BusinessException(ResultCodeEnum.ACCOUNT_NOT_EXIST);
        }

        // 2. 使用 PasswordEncoder 校验旧密码
        if (!passwordEncoder.matches(oldPassword, dbPassword)) {
            throw new BusinessException(ResultCodeEnum.LOGIN_FAIL);
        }

        // 3. 使用 PasswordEncoder 加密新密码
        String encodedPassword = passwordEncoder.encode(newPassword);

        // 4. 更新数据库
        int rows = sysUserMapper.updatePassword(userId, encodedPassword);
        if (rows <= 0) {
            throw new BusinessException(ResultCodeEnum.DB_OPERATE_ERROR);
        }

        // 5. 清除 Redis 登录缓存，强制重新登录
        redisTemplate.delete("login:" + userId);

        log.info("用户修改密码成功，userId={}", userId);
    }

    @Override
    @CacheEvict(cacheNames = "user", key = "#userId")
    public String uploadAvatar(Long userId, MultipartFile file) {
        // 基本校验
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

            // 确保 bucket 存在
            boolean found = minioClient.bucketExists(
                    BucketExistsArgs.builder().bucket(bucketName).build());
            if (!found) {
                minioClient.makeBucket(
                        MakeBucketArgs.builder().bucket(bucketName).build());
            }

            // 生成唯一文件名：avatar/{userId}/{uuid}.ext
            String originalFilename = file.getOriginalFilename();
            String ext = "";
            if (originalFilename != null && originalFilename.lastIndexOf(".") != -1) {
                ext = originalFilename.substring(originalFilename.lastIndexOf("."));
            }
            String objectName = "avatar/" + userId + "/" + UUID.randomUUID() + ext;

            // 上传到 MinIO
            minioClient.putObject(
                    PutObjectArgs.builder()
                            .bucket(bucketName)
                            .object(objectName)
                            .stream(file.getInputStream(), file.getSize(), -1)
                            .contentType(contentType)
                            .build());

            // 拼接访问 URL
            String url = minioConfig.getEndpointUrl() + "/" + bucketName + "/" + objectName;

            // 更新用户头像字段
            SysUser sysUser = new SysUser();
            sysUser.setId(userId);
            sysUser.setAvatar(url);
            int rows = sysUserMapper.updateProfile(sysUser);
            if (rows <= 0) {
                throw new BusinessException(ResultCodeEnum.DB_OPERATE_ERROR);
            }

            log.info("用户上传头像成功，userId={}，url={}", userId, url);
            return url;
        } catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            log.error("头像上传失败，userId={}", userId, e);
            throw new BusinessException(ResultCodeEnum.FILE_UPLOAD_ERROR);
        }
    }
}
