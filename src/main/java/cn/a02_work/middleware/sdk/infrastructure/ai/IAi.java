package cn.a02_work.middleware.sdk.infrastructure.ai;

import cn.a02_work.middleware.sdk.infrastructure.ai.deepseek.dto.ChatCompletionRequestDTO;
import cn.a02_work.middleware.sdk.infrastructure.ai.deepseek.dto.ChatCompletionResponseDTO;

/**
 * AI 模型调用接口，定义代码评审所需的对话补全能力。
 */
public interface IAi {

    ChatCompletionResponseDTO completions(ChatCompletionRequestDTO requestDTO) throws Exception;

}
