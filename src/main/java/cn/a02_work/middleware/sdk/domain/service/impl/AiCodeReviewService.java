package cn.a02_work.middleware.sdk.domain.service.impl;

import cn.a02_work.middleware.sdk.domain.model.Model;
import cn.a02_work.middleware.sdk.domain.model.TemplateKey;
import cn.a02_work.middleware.sdk.domain.service.AbstractAiCodeReviewService;
import cn.a02_work.middleware.sdk.infrastructure.ai.IAi;
import cn.a02_work.middleware.sdk.infrastructure.ai.deepseek.dto.ChatCompletionRequestDTO;
import cn.a02_work.middleware.sdk.infrastructure.ai.deepseek.dto.ChatCompletionResponseDTO;
import cn.a02_work.middleware.sdk.infrastructure.git.GitCommand;
import cn.a02_work.middleware.sdk.infrastructure.weixin.WeiXin;
import cn.a02_work.middleware.sdk.infrastructure.weixin.dto.TemplateMessageDTO;
import com.google.common.collect.Lists;
import org.eclipse.jgit.api.errors.GitAPIException;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * AI 代码评审服务实现，串联获取 diff、AI 评审、记录结果与消息通知流程。
 */
public class AiCodeReviewService extends AbstractAiCodeReviewService {
    public AiCodeReviewService(GitCommand gitCommand, IAi ai, WeiXin weiXin) {
        super(gitCommand, ai, weiXin);
    }

    @Override
    protected String getDiffCode() throws IOException, InterruptedException {
        return gitCommand.diff();
    }

    @Override
    protected String codeReview(String diffCode) throws Exception {
        ChatCompletionRequestDTO chatCompletionRequest = new ChatCompletionRequestDTO(
                Model.DEEPSEEK_FLASE.getCode(),
                Lists.newArrayList(
                        new ChatCompletionRequestDTO.Message("user", "你是一个高级编程架构师，精通各类场景方案、架构设计和编程语言请，请您根据git diff记录，对代码做出评审。代码为:"),
                        new ChatCompletionRequestDTO.Message("user", diffCode)),
                new ChatCompletionRequestDTO.Thinking("enabled"),
                "high",
                false);
        ChatCompletionResponseDTO completions = ai.completions(chatCompletionRequest);
        return extractReviewContent(completions);
    }

    private String extractReviewContent(ChatCompletionResponseDTO completions) {
        if (completions == null || completions.choices() == null || completions.choices().isEmpty()) {
            throw new IllegalStateException("DeepSeek 返回结果为空或没有可用回复");
        }

        ChatCompletionResponseDTO.Choice choice = completions.choices().getFirst();
        if (choice == null || choice.message() == null) {
            throw new IllegalStateException("DeepSeek 返回的回复结构不完整");
        }

        String content = choice.message().content();
        if (content == null || content.isBlank()) {
            throw new IllegalStateException("DeepSeek 返回的评审内容为空");
        }
        return content;
    }

    @Override
    protected String recordCodeReview(String recommend) throws GitAPIException, IOException {
        return gitCommand.commitAndPush(recommend);
    }

    @Override
    protected void pushMessage(String logUrl) throws Exception {
        HashMap<String, Map<String, String>> data = new HashMap<>();
        TemplateMessageDTO.put(data, TemplateKey.REPO_NAME, gitCommand.getProject());
        TemplateMessageDTO.put(data, TemplateKey.BRANCH_NAME, gitCommand.getBranch());
        TemplateMessageDTO.put(data, TemplateKey.COMMIT_AUTHOR, gitCommand.getAuthor());
        TemplateMessageDTO.put(data, TemplateKey.COMMIT_MESSAGE, gitCommand.getMessage());

        weiXin.sendTemplateMessage(logUrl, data);
    }
}
