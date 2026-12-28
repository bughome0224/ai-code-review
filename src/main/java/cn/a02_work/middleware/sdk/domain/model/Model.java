package cn.a02_work.middleware.sdk.domain.model;

/**
 * 可用的 AI 模型枚举。
 */
public enum Model {
    DEEPSEEK_V4_PRO("deepseek-v4-pro", ""),
    DEEPSEEK_FLASE("deepseek-flash", "");
    private final String code;
    private final String desc;

    Model(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public String getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }
}
