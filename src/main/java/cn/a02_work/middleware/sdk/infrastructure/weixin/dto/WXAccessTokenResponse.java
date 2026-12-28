package cn.a02_work.middleware.sdk.infrastructure.weixin.dto;

import com.alibaba.fastjson2.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * 微信获取 access_token 接口的响应体。
 *
 * @param accessToken 接口调用凭证
 * @param expiresIn 凭证有效时间，单位为秒
 * @param errcode 错误码
 * @param errmsg 错误信息
 */
public record WXAccessTokenResponse(
        @JsonProperty("access_token") String accessToken,
        @JsonProperty("expires_in") Integer expiresIn,
        Integer errcode,
        String errmsg) {
}
