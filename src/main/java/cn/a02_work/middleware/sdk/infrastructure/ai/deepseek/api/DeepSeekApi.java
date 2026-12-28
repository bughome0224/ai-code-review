package cn.a02_work.middleware.sdk.infrastructure.ai.deepseek.api;

import cn.a02_work.middleware.sdk.infrastructure.ai.deepseek.dto.ChatCompletionRequestDTO;
import cn.a02_work.middleware.sdk.infrastructure.ai.deepseek.dto.ChatCompletionResponseDTO;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;

/**
 * DeepSeek 对话补全 REST API 接口定义（基于 Retrofit）。
 *
 * <p>接口方法返回 {@link Call}，由调用方负责发起请求，并校验 HTTP 状态及响应结果。</p>
 */
public interface DeepSeekApi {

    /**
     * 调用 DeepSeek 对话补全接口，根据对话消息生成模型回复。
     *
     * <p>接口地址：{@code POST https://api.deepseek.com/chat/completions}。</p>
     *
     * <p>接口文档：<a href="https://api-docs.deepseek.com/zh-cn/api/create-chat-completion">DeepSeek 官方文档</a>。</p>
     *
     * @param authorization 请求头中的鉴权信息，格式为 {@code "Bearer <API Key>"}
     * @param requestDTO 对话补全请求参数
     * @return 包含模型回复和 token 用量等信息的调用对象
     * @see ChatCompletionRequestDTO
     * @see ChatCompletionResponseDTO
     */
    @POST("chat/completions")
    Call<ChatCompletionResponseDTO> completions(
            @Header("Authorization") String authorization,
            @Body ChatCompletionRequestDTO requestDTO);
}
