package cn.a02_work.middleware.sdk.infrastructure.weixin.api;

import cn.a02_work.middleware.sdk.infrastructure.weixin.dto.TemplateMessageDTO;
import cn.a02_work.middleware.sdk.infrastructure.weixin.dto.WXAccessTokenResponse;
import cn.a02_work.middleware.sdk.infrastructure.weixin.dto.WeiXinResponse;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/**
 * 微信公众平台 REST API 接口定义（基于 Retrofit）。
 *
 * <p>接口方法返回 {@link Call}，由调用方负责发起请求，并校验 HTTP 状态及
 * 响应体中的业务错误码。</p>
 */
public interface WeiXinApi {

    /**
     * 获取微信接口调用凭证（access_token）。
     *
     * <p>接口地址：{@code GET https://api.weixin.qq.com/cgi-bin/token}。</p>
     *
     * <p>接口文档：<a href="https://developers.weixin.qq.com/doc/service/api/base/api_getaccesstoken.html">微信官方文档</a>。</p>
     *
     * @param grantType 授权类型，固定为 {@code "client_credential"}
     * @param appid 公众号或小程序的 AppID
     * @param secret 公众号或小程序的 AppSecret
     * @return 包含 access_token、有效期及错误信息的调用对象
     * @see WXAccessTokenResponse
     */
    @GET("cgi-bin/token")
    Call<WXAccessTokenResponse> getAccessToken(
            @Query("grant_type") String grantType,
            @Query("appid") String appid,
            @Query("secret") String secret);

    /**
     * 发送微信模板消息。
     *
     * <p>接口地址：{@code POST https://api.weixin.qq.com/cgi-bin/message/template/send}。</p>
     *
     * <p>接口文档：<a href="https://developers.weixin.qq.com/doc/service/api/notify/template/api_sendtemplatemessage.html">微信官方文档</a>。</p>
     *
     * @param accessToken 接口调用凭证，可通过 {@link #getAccessToken(String, String, String)} 获取
     * @param message 模板消息内容，包括接收者、模板 ID、跳转链接和模板数据
     * @return 包含业务错误码、错误信息和消息 ID 的调用对象
     * @see #getAccessToken(String, String, String)
     * @see WeiXinResponse
     */
    @POST("cgi-bin/message/template/send")
    Call<WeiXinResponse> sendTemplateMessage(
            @Query("access_token") String accessToken,
            @Body TemplateMessageDTO message);
}
