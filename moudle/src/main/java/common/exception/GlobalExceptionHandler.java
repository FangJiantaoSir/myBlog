package common.exception;

import common.Result;
import common.ResultCodeEnum;
import common.exception.BusinessException;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.security.core.AuthenticationException;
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

    // ========== 新增：权限不足异常捕获 ==========
    @ExceptionHandler(PermissionDeniedException.class)
    public Result<?> handlePermissionDenied(PermissionDeniedException e) {
        // 权限标识只记录到日志，不暴露给前端
        log.warn("【权限不足】缺失权限标识：{}", e.getPermission());
        return Result.build(null, ResultCodeEnum.NO_PERMISSION);
    }

    /**
     * Spring Security 默认 AccessDeniedException 兜底处理
     */
    @ExceptionHandler(AccessDeniedException.class)
    public Result<?> handleAccessDeniedException(AccessDeniedException e) {
        log.warn("【权限不足异常】msg:{}", e.getMessage());
        return Result.build(null, ResultCodeEnum.NO_PERMISSION);
    }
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
     * Security 认证异常 - 用户名或密码错误
     */
    @ExceptionHandler(BadCredentialsException.class)
    public Result<?> badCredentialsExceptionHandler(BadCredentialsException e) {
        log.error("【认证失败】用户名或密码错误: {}", e.getMessage());
        return Result.build(null, ResultCodeEnum.LOGIN_FAIL);
    }

    /**
     * Security 认证异常 - 账号已被禁用
     */
    @ExceptionHandler(DisabledException.class)
    public Result<?> disabledExceptionHandler(DisabledException e) {
        log.error("【认证失败】账号已被禁用: {}", e.getMessage());
        return Result.build(null, ResultCodeEnum.ACCOUNT_DISABLED);
    }

    /**
     * Security 认证异常 - 用户不存在
     */
    @ExceptionHandler(InternalAuthenticationServiceException.class)
    public Result<?> internalAuthenticationServiceExceptionHandler(InternalAuthenticationServiceException e) {
        log.error("【认证失败】用户不存在: {}", e.getMessage());
        return Result.build(null, ResultCodeEnum.ACCOUNT_NOT_EXIST);
    }

    /**
     * Security 其他认证异常
     */
    @ExceptionHandler(AuthenticationException.class)
    public Result<?> authenticationExceptionHandler(AuthenticationException e) {
        log.error("【认证异常】{}", e.getMessage());
        return Result.build(null, ResultCodeEnum.NOT_LOGIN);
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