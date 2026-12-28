package cn.a02_work.middleware.sdk.infrastructure.weixin;

import cn.a02_work.middleware.sdk.infrastructure.weixin.api.WeiXinApi;
import cn.a02_work.middleware.sdk.infrastructure.weixin.dto.TemplateMessageDTO;
import cn.a02_work.middleware.sdk.infrastructure.weixin.dto.WXAccessTokenResponse;
import cn.a02_work.middleware.sdk.infrastructure.weixin.dto.WeiXinResponse;
import okhttp3.OkHttpClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.jackson.JacksonConverterFactory;

import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * 微信公众平台客户端，负责获取 access_token 并发送模板消息通知。
 */
public class WeiXin {

    private final Logger logger = LoggerFactory.getLogger(WeiXin.class);
    private static final String BASE_URL = "https://api.weixin.qq.com/";

    private final String appid;
    private final String secret;
    private final String touser;
    private final String template_id;
    private final WeiXinApi api;

    public WeiXin(String appid, String secret, String touser, String template_id) {
        this.appid = appid;
        this.secret = secret;
        this.touser = touser;
        this.template_id = template_id;

        this.api = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(new OkHttpClient.Builder()
                        .connectTimeout(10, TimeUnit.SECONDS)
                        .readTimeout(30, TimeUnit.SECONDS)
                        .build())
                .addConverterFactory(JacksonConverterFactory.create())
                .build()
                .create(WeiXinApi.class);
    }

    public void sendTemplateMessage(String logUrl, Map<String, Map<String, String>> data) throws Exception {
        Response<WXAccessTokenResponse> accessTokenResponse = api.getAccessToken("client_credential", appid, secret).execute();
        WXAccessTokenResponse token = accessTokenResponse.body();

        if (!accessTokenResponse.isSuccessful() || token == null || token.accessToken() == null) {
            throw new IllegalStateException("获取微信 access_token 失败: HTTP " + accessTokenResponse.code()
                    + (token == null ? "" : ", errcode=" + token.errcode() + ", errmsg=" + token.errmsg()));
        }

        TemplateMessageDTO templateMessageDTO = new TemplateMessageDTO(touser, template_id);
        templateMessageDTO.setUrl(logUrl);
        templateMessageDTO.setData(data);

        Response<WeiXinResponse> response =
                api.sendTemplateMessage(token.accessToken(), templateMessageDTO).execute();
        WeiXinResponse body = response.body();

        if (!response.isSuccessful() || body == null || body.errcode() != 0) {
            throw new IllegalStateException("发送微信模板消息失败: HTTP " + response.code()
                    + (body == null ? "" : ", errcode=" + body.errcode() + ", errmsg=" + body.errmsg()));
        }
        logger.info("ai-code-review weixin template message! {}", body);

    }
}
