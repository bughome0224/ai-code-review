package cn.a02_work.middleware.sdk.domain.service;

import cn.a02_work.middleware.sdk.infrastructure.ai.IAi;
import cn.a02_work.middleware.sdk.infrastructure.git.GitCommand;
import cn.a02_work.middleware.sdk.infrastructure.weixin.WeiXin;
import org.eclipse.jgit.api.errors.GitAPIException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

/**
 * AI 代码评审服务的抽象模板，定义评审流程骨架，并将各步骤延迟到子类实现。
 */
public abstract class AbstractAiCodeReviewService implements IAiCodeReviewService {

    private final Logger logger = LoggerFactory.getLogger(AbstractAiCodeReviewService.class);

    protected final GitCommand gitCommand;
    protected final IAi ai;
    protected final WeiXin weiXin;

    public AbstractAiCodeReviewService(GitCommand gitCommand, IAi ai, WeiXin weiXin) {
        this.gitCommand = gitCommand;
        this.ai = ai;
        this.weiXin = weiXin;
    }

    @Override
    public void exec() {
        try {
            // 1、获取提交代码
            String diffCode = getDiffCode();
            // 2、开始评审代码
            String recommend = codeReview(diffCode);
            // 3、记录评审结果;返回日志地址
            String logUrl = recordCodeReview(recommend);
            // 4、发送消息通知;日志地址、通知的呢日哦给你
            pushMessage(logUrl);
        } catch (Exception e) {
            logger.error("ai code review exec error", e);
        }
    }

    protected abstract String getDiffCode() throws IOException, InterruptedException;

    protected abstract String codeReview(String diffCode) throws Exception;

    protected abstract String recordCodeReview(String recommend) throws GitAPIException, IOException;

    protected abstract void pushMessage(String logUrl) throws Exception;
}
