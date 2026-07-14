package common;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;

/**
 * 统一响应状态码枚举
 * @author xxx
 */
@Getter
@Schema(description = "响应状态码枚举")
public enum ResultCodeEnum {

    // ============ 成功 2xxx ============
    @Schema(description = "操作成功")
    SUCCESS(200, "操作成功"),

    // ============ 客户端错误 4xxx ============
    @Schema(description = "请求参数错误")
    PARAM_ERROR(40000, "请求参数错误"),
    @Schema(description = "参数缺失")
    PARAM_MISS(40001, "必要参数缺失"),
    @Schema(description = "参数格式非法")
    PARAM_FORMAT_ERROR(40002, "参数格式非法"),

    @Schema(description = "未登录，请先登录")
    NOT_LOGIN(40100, "未登录，请先登录"),
    @Schema(description = "登录已过期，请重新登录")
    LOGIN_EXPIRED(40101, "登录已过期，请重新登录"),
    @Schema(description = "账号或密码错误")
    LOGIN_FAIL(40102, "账号或密码错误"),
    @Schema(description = "账号已被禁用")
    ACCOUNT_DISABLED(40103, "账号已被禁用"),
    @Schema(description = "账号不存在")
    ACCOUNT_NOT_EXIST(40104, "账号不存在"),

    @Schema(description = "权限不足，禁止访问")
    NO_PERMISSION(40300, "权限不足，禁止访问"),
    @Schema(description = "无接口操作权限")
    API_FORBIDDEN(40301, "无接口操作权限"),

    @Schema(description = "资源不存在")
    NOT_FOUND(40400, "资源不存在"),
    @Schema(description = "请求方式不支持")
    METHOD_NOT_ALLOWED(40500, "请求方式不支持"),

    @Schema(description = "请求过于频繁，请稍后重试")
    REQUEST_LIMIT(42900, "请求过于频繁，请稍后重试"),

    // ============ 服务端异常 5xxx ============
    @Schema(description = "服务器内部异常")
    SERVER_ERROR(50000, "服务器内部异常"),
    @Schema(description = "数据库操作失败")
    DB_OPERATE_ERROR(50001, "数据库操作失败"),
    @Schema(description = "文件上传失败")
    FILE_UPLOAD_ERROR(50002, "文件上传失败"),
    @Schema(description = "第三方接口调用失败")
    THIRD_API_ERROR(50003, "第三方接口调用失败"),
    @Schema(description = "验证码发送失败")
    CAPTCHA_SEND_ERROR(50004, "验证码发送失败"),

    // ============ 自定义业务异常 6xxx ============
    @Schema(description = "数据已存在，请勿重复添加")
    DATA_EXIST(60000, "数据已存在，请勿重复添加"),
    @Schema(description = "数据校验不通过")
    DATA_VALID_FAIL(60001, "数据校验不通过"),
    @Schema(description = "商品库存不足")
    STOCK_SHORTAGE(60002, "商品库存不足"),
    @Schema(description = "订单状态异常，无法操作")
    ORDER_STATUS_ERROR(60003, "订单状态异常，无法操作"),
    @Schema(description = "验证码校验失败")
    VALIDATECODE_ERROR(60004, "验证码校验失败");

    @Schema(description = "状态码")
    private final Integer code;

    @Schema(description = "提示信息")
    private final String message;

    ResultCodeEnum(Integer code, String message) {
        this.code = code;
        this.message = message;
    }

    /**
     * 根据code获取枚举
     */
    public static ResultCodeEnum getByCode(Integer code) {
        for (ResultCodeEnum value : ResultCodeEnum.values()) {
            if (value.getCode().equals(code)) {
                return value;
            }
        }
        return SERVER_ERROR;
    }
}