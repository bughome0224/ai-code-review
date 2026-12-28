package cn.a02_work.middleware.sdk.infrastructure.weixin.dto;

/**
 * 微信接口的通用响应体。
 *
 * @param msgid   消息ID，仅在发送类接口成功时返回，失败时为 {@code 0}
 * @param errcode 错误码，{@code 0} 表示成功
 * @param errmsg 错误信息
 */
public record WeiXinResponse(int errcode, String errmsg, Long msgid) {
}
