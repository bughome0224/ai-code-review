package cn.a02_work.middleware.sdk.infrastructure.ai.deepseek.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * DeepSeek 对话补全（Chat Completions）接口的响应体。
 *
 * <p>将接口返回的 JSON 反序列化为本类型后，从 {@code choices} 中读取模型回复。</p>
 *
 * @param id 本次补全请求的唯一标识
 * @param object 响应对象类型
 * @param created 响应创建时间，Unix 时间戳（秒）
 * @param model 本次请求实际使用的模型名称
 * @param choices 候选回复列表
 * @param usage token 用量统计
 * @param systemFingerprint 后端配置指纹，用于追踪模型配置变化
 */
public record ChatCompletionResponseDTO(
        String id,
        String object,
        long created,
        String model,
        List<Choice> choices,
        Usage usage,
        @JsonProperty("system_fingerprint") String systemFingerprint) {

    /**
     * 对话补全响应中的一条候选回复。
     *
     * @param index 候选回复在列表中的序号，从 0 开始
     * @param message 模型生成的回复消息
     * @param logprobs 对数概率信息；未开启或未返回时为 {@code null}
     * @param finishReason 回复结束原因，例如 {@code "stop"}、{@code "length"}
     */
    public record Choice(
            int index,
            Message message,
            Object logprobs,
            @JsonProperty("finish_reason") String finishReason) {
    }

    /**
     * 模型生成的回复消息。
     *
     * @param role 消息角色，通常为 {@code "assistant"}
     * @param content 消息正文
     * @param reasoningContent 模型的思考过程内容；普通回复中为 {@code null}
     */
    public record Message(
            String role,
            String content,
            @JsonProperty("reasoning_content") String reasoningContent) {

        /**
         * 使用角色和正文创建一条不包含思考过程的消息。
         *
         * @param role 消息角色
         * @param content 消息正文
         */
        public Message(String role, String content) {
            this(role, content, null);
        }
    }

    /**
     * 本次对话补全请求的 token 用量统计。
     *
     * @param promptTokens 输入提示词占用的 token 数
     * @param completionTokens 模型输出占用的 token 数
     * @param totalTokens 本次请求消耗的总 token 数
     * @param promptTokensDetails 输入 token 的用量明细
     * @param completionTokensDetails 输出 token 的用量明细
     * @param promptCacheHitTokens 输入 token 中命中上下文缓存的 token 数
     * @param promptCacheMissTokens 输入 token 中未命中上下文缓存的 token 数
     */
    public record Usage(
            @JsonProperty("prompt_tokens") int promptTokens,
            @JsonProperty("completion_tokens") int completionTokens,
            @JsonProperty("total_tokens") int totalTokens,
            @JsonProperty("prompt_tokens_details") PromptTokensDetails promptTokensDetails,
            @JsonProperty("completion_tokens_details") CompletionTokensDetails completionTokensDetails,
            @JsonProperty("prompt_cache_hit_tokens") int promptCacheHitTokens,
            @JsonProperty("prompt_cache_miss_tokens") int promptCacheMissTokens) {
    }

    /**
     * 输入提示词的 token 用量明细。
     *
     * @param cachedTokens 输入中命中上下文缓存的 token 数
     */
    public record PromptTokensDetails(
            @JsonProperty("cached_tokens") int cachedTokens) {
    }

    /**
     * 模型输出的 token 用量明细。
     *
     * @param reasoningTokens 推理模型生成思维链所消耗的 token 数
     * @param safetyTokens 安全审核产生的 token 数，已包含在 {@code completionTokens} 中；
     *                     仅在安全审核等级为 high 时返回
     */
    public record CompletionTokensDetails(
            @JsonProperty("reasoning_tokens") int reasoningTokens,
            @JsonProperty("safety_tokens") int safetyTokens) {
    }
}
