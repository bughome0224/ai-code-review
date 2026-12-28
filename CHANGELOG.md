# 更新日志

本文件记录项目正式版本的上线内容。格式参考 [Keep a Changelog](https://keepachangelog.com/zh-CN/1.1.0/)，版本号遵循 [语义化版本](https://semver.org/lang/zh-CN/)。

## [1.0.0] - 2026-12-28

### 新增

- **DeepSeek 代码评审**：读取最近一次 Git 提交的 diff，调用 DeepSeek Chat Completions 接口生成评审意见（默认 `deepseek-flash`，开启思考模式，`reasoning_effort=high`）
- **评审报告归档**：将评审结果以 Markdown 写入独立日志仓库 `YYYY-MM-DD/<项目>-<分支>-<作者>-<时间戳>.md`，自动提交、推送并返回 GitHub 访问链接
- **微信通知**：通过微信公众号模板消息推送评审结果，消息包含项目名称、分支名称、提交者、提交信息与报告链接
- **GitHub Actions 自动评审**：提供远程 JAR 工作流，在 `master` 分支的 push / pull request 时自动下载发布版 JAR 并执行代码评审
- **可执行 JAR 交付**：单模块 Maven 工程，基于 JDK 21 构建，通过 `maven-shade-plugin` 打包为可直接运行的 `ai-code-review-1.0.jar`
- **环境变量配置**：通过环境变量注入 DeepSeek API Key、GitHub 日志仓库地址与 Token、微信公众平台参数及提交元信息，无需修改代码即可运行

### 发布信息

- 发布仓库：`bughome0224/ai-code-review`
- Release 页面：https://github.com/bughome0224/ai-code-review/releases/tag/v1.0.0
- 发布附件：`ai-code-review-1.0.jar`（15,187,573 bytes，可执行 fat jar）
- 运行环境：JDK 21
- 主类：`cn.a02_work.middleware.sdk.AiCodeReview`
- SHA-256：`97512696012b464dceca6496eac13476a088adcf33289890dc28fc12477e63f4`
