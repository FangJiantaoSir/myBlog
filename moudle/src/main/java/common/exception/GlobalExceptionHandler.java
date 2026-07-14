package common.exception;

import common.Result;
import common.ResultCodeEnum;
import common.exception.BusinessException;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

/**
 * 全局统一异常处理器
 * 拦截所有Controller抛出异常，统一封装返回结果
 */
@Slf4j
@RestControllerAdvice
@Schema(description = "全局异常统一处理")
public class GlobalExceptionHandler {

    /**
     * 自定义业务异常
     */
    @ExceptionHandler(BusinessException.class)
    public Result<?> businessExceptionHandler(BusinessException e) {
        log.error("【业务异常】code:{},msg:{}", e.getCode(), e.getMessage());
        return Result.build(null , e.getCode(), e.getMessage());
    }

    /**
     * @RequestBody 参数校验异常 JSON入参
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<?> validExceptionHandler(MethodArgumentNotValidException e) {
        String msg = e.getBindingResult().getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining("，"));
        log.error("【参数校验异常】{}", msg);
        return Result.build(null , ResultCodeEnum.PARAM_ERROR);
    }

    /**
     * form表单对象绑定校验
     */
    @ExceptionHandler(BindException.class)
    public Result<?> bindExceptionHandler(BindException e) {
        String msg = e.getBindingResult().getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining("，"));
        log.error("【表单参数异常】{}", msg);
        return Result.build(null , ResultCodeEnum.PARAM_ERROR);
    }

    /**
     * @RequestParam 单个参数校验
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public Result<?> constraintExceptionHandler(ConstraintViolationException e) {
        String msg = e.getConstraintViolations().stream()
                .map(ConstraintViolation::getMessage)
                .collect(Collectors.joining("，"));
        log.error("【单个参数校验异常】{}", msg);
        return Result.build(null , ResultCodeEnum.PARAM_ERROR);
    }


    /**
     * 系统未知异常兜底
     */
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Result<?> exceptionHandler(Exception e) {
        log.error("【系统未知异常】", e);
        return Result.build(null , ResultCodeEnum.SERVER_ERROR);
    }
}