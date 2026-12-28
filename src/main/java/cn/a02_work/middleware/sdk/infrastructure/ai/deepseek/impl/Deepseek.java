package cn.a02_work.middleware.sdk.infrastructure.ai.deepseek.impl;

import cn.a02_work.middleware.sdk.infrastructure.ai.IAi;
import cn.a02_work.middleware.sdk.infrastructure.ai.deepseek.api.DeepSeekApi;
import cn.a02_work.middleware.sdk.infrastructure.ai.deepseek.dto.ChatCompletionRequestDTO;
import cn.a02_work.middleware.sdk.infrastructure.ai.deepseek.dto.ChatCompletionResponseDTO;
import okhttp3.OkHttpClient;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.jackson.JacksonConverterFactory;

import java.util.concurrent.TimeUnit;

/**
 * DeepSeek 大模型客户端实现，基于 Retrofit 调用对话补全接口。
 */
public class Deepseek implements IAi {

    private final DeepSeekApi api;
    private final String authorization;
    private static final String BASE_URL = "https://api.deepseek.com";

    public Deepseek(String apiKey) {
        this.authorization = "Bearer " + apiKey;

        // DeepSeek 思考模式耗时较长，OkHttp 默认 10s 读超时不够
        OkHttpClient client = new OkHttpClient.Builder()
                .connectTimeout(30, TimeUnit.SECONDS)
                .readTimeout(120, TimeUnit.SECONDS)
                .writeTimeout(60, TimeUnit.SECONDS)
                .build();

        this.api = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(client)
                .addConverterFactory(JacksonConverterFactory.create())
                .build()
                .create(DeepSeekApi.class);
    }

    @Override
    public ChatCompletionResponseDTO completions(ChatCompletionRequestDTO requestDTO) throws Exception {

        Response<ChatCompletionResponseDTO> response = api.completions(authorization, requestDTO).execute();
        if (!response.isSuccessful() || response.body() == null) {
            String error = response.errorBody() == null ? "" : response.errorBody().string();
            throw new IllegalStateException(
                    "DeepSeek 调用失败: HTTP " + response.code() + " " + error);
        }
        return response.body();
    }
}
