package cn.a02_work.middleware.sdk.infrastructure.ai.deepseek.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * DeepSeek 对话补全（Chat Completions）接口的请求参数。
 *
 * @param model 使用的模型名称
 * @param messages 对话消息列表，按对话顺序排列
 * @param thinking 深度思考模式配置
 * @param reasoningEffort 推理强度，例如 {@code "high"}
 * @param stream 是否以流式方式返回响应；{@code false} 表示一次性返回完整结果
 */
public record ChatCompletionRequestDTO(
        String model,
        List<Message> messages,
        Thinking thinking,
        @JsonProperty("reasoning_effort") String reasoningEffort,
        boolean stream) {

    /**
     * 对话消息。
     *
     * @param role 消息角色，例如 {@code "system"}、{@code "user"}
     * @param content 消息内容
     */
    public record Message(String role, String content) {
    }

    /**
     * 深度思考模式配置。
     *
     * @param type 思考模式类型，例如 {@code "enabled"}
     */
    public record Thinking(String type) {
    }
}
