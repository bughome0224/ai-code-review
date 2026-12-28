package cn.a02_work.middleware.sdk;

import cn.a02_work.middleware.sdk.domain.service.impl.AiCodeReviewService;
import cn.a02_work.middleware.sdk.infrastructure.ai.deepseek.impl.Deepseek;
import cn.a02_work.middleware.sdk.infrastructure.git.GitCommand;
import cn.a02_work.middleware.sdk.infrastructure.weixin.WeiXin;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AiCodeReview {

    private final static Logger logger = LoggerFactory.getLogger(AiCodeReview.class);

    public static void main(String[] args) throws Exception {
        GitCommand gitCommand = new GitCommand(
                getEnv("LOG_REPO_URL"),
                getEnv("REPO_TOKEN"),
                getEnv("COMMIT_PROJECT"),
                getEnv("COMMIT_BRANCH"),
                getEnv("COMMIT_AUTHOR"),
                getEnv("COMMIT_MESSAGE")
        );

        WeiXin weiXin = new WeiXin(
                getEnv("WEIXIN_APPID"),
                getEnv("WEIXIN_SECRET"),
                getEnv("WEIXIN_TOUSER"),
                getEnv("WEIXIN_TEMPLATE_ID")
        );

        Deepseek deepseek = new Deepseek(getEnv("DEEPSEEK_API_KEY"));

        AiCodeReviewService aiCodeReviewService = new AiCodeReviewService(gitCommand, deepseek, weiXin);
        aiCodeReviewService.exec();

        logger.info("ai code review success");

    }

    private static String getEnv(String key) {
        String value = System.getenv(key);
        if (null == value || value.isEmpty()) {
            throw new RuntimeException("value is null");
        }
        return value;
    }
}
