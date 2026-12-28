# 更新日志

本文件记录项目正式版本的上线内容。格式参考 [Keep a Changelog](https://keepachangelog.com/zh-CN/1.1.0/)，版本号遵循 [语义化版本](https://semver.org/lang/zh-CN/)。

## [1.0.2] - 2026-12-28

### 变更

- **包名与 groupId 统一**：将源码包路径与 `groupId` 从 `cn.a02_work.middleware` 统一为 `cn.a02work.middleware`，并同步更新全部 import、Maven 主类配置、`MANIFEST.MF` 及文档中的主类记录

### 发布信息

- 发布仓库：`bughome0224/ai-code-review`
- Release 页面：https://github.com/bughome0224/ai-code-review/releases/tag/v1.0.2
- 发布附件：`ai-code-review-1.0.jar`（可执行 fat jar）
- 运行环境：JDK 21
- 主类：`cn.a02work.middleware.sdk.AiCodeReview`

## [1.0.1] - 2026-12-28

### 变更

- **文档完善**：README 补充功能介绍、工作流程、环境要求、构建方式、环境变量配置、本地运行示例、GitHub Actions 使用方式及常见问题排查说明
- **工作流说明修正**：README 中的触发方式说明与实际配置保持一致，工作流在向 `master` 分支 push 或 pull request 时自动触发
- **远程工作流下载地址**：改为从 GitHub 最新正式 Release（`releases/latest/download/ai-code-review-1.0.jar`）下载可执行 JAR，后续发布新版本无需修改工作流（发布资产文件名需保持不变）

### 发布信息

- 发布仓库：`bughome0224/ai-code-review`
- Release 页面：https://github.com/bughome0224/ai-code-review/releases/tag/v1.0.1
- 发布附件：`ai-code-review-1.0.jar`（9,629,312 bytes，可执行 fat jar）
- 运行环境：JDK 21
- 主类：`cn.a02_work.middleware.sdk.AiCodeReview`
- SHA-256：`4aba2c8d02181efff6027aa9e0bd86a4152e6f6ea9f82f5f4934a57297ed54c5`

## [1.0.0] - 2026-12-28

### 变更

- **精简依赖**：移除未使用的 Guava、fastjson2、java-jwt 与 Jackson 直接依赖，评审请求消息改用 JDK 原生 `List.of`，清理无用导入
- **构建插件调整**：使用 maven-resources-plugin 3.3.1、maven-compiler-plugin 3.11.0，升级 maven-jar-plugin 至 3.4.2，移除 surefire 跳过测试配置
- **工作流触发收敛**：GitHub Actions 仅在 `master` 分支的 push / pull_request 时自动执行代码评审

### 修复

- **可执行 JAR 启动失败**：打包时过滤依赖自带的 `META-INF/*.SF`、`META-INF/*.DSA`、`META-INF/*.RSA`、`META-INF/*.EC` 签名文件，修复 `Invalid signature file digest for Manifest main attributes` 启动异常
- **远程工作流下载地址**：改为从 `v1.0.0` Release 下载 `ai-code-review-1.0.jar`

### 发布信息

- 发布仓库：`bughome0224/ai-code-review`
- Release 页面：https://github.com/bughome0224/ai-code-review/releases/tag/v1.0.0
- 发布附件：`ai-code-review-1.0.jar`（9,629,312 bytes，可执行 fat jar）
- 运行环境：JDK 21
- 主类：`cn.a02_work.middleware.sdk.AiCodeReview`
- SHA-256：`dbbdb1395f69e8a8be7426b76f0d11823b7c59ca2d56ca87ecdca41199d64e57`

## [0.0.1] - 2026-12-28

### 新增

- **DeepSeek 代码评审**：读取最近一次 Git 提交的 diff，调用 DeepSeek Chat Completions 接口生成评审意见（默认 `deepseek-flash`，开启思考模式，`reasoning_effort=high`）
- **评审报告归档**：将评审结果以 Markdown 写入独立日志仓库 `YYYY-MM-DD/<项目>-<分支>-<作者>-<时间戳>.md`，自动提交、推送并返回 GitHub 访问链接
- **微信通知**：通过微信公众号模板消息推送评审结果，消息包含项目名称、分支名称、提交者、提交信息与报告链接
- **GitHub Actions 自动评审**：提供远程 JAR 工作流，在 `master` 分支的 push / pull request 时自动下载发布版 JAR 并执行代码评审
- **可执行 JAR 交付**：单模块 Maven 工程，基于 JDK 21 构建，通过 `maven-shade-plugin` 打包为可直接运行的 `ai-code-review-1.0.jar`
- **环境变量配置**：通过环境变量注入 DeepSeek API Key、GitHub 日志仓库地址与 Token、微信公众平台参数及提交元信息，无需修改代码即可运行

### 修复

- **可执行 JAR 启动失败**：打包时过滤依赖自带的 `META-INF/*.SF`、`META-INF/*.DSA`、`META-INF/*.RSA`、`META-INF/*.EC` 签名文件，修复 `Invalid signature file digest for Manifest main attributes` 启动异常

### 发布信息

- 发布仓库：`bughome0224/ai-code-review`
- Release 页面：https://github.com/bughome0224/ai-code-review/releases/tag/v0.0.1
- 发布附件：`ai-code-review-1.0.jar`（15,097,287 bytes，可执行 fat jar）
- 运行环境：JDK 21
- 主类：`cn.a02_work.middleware.sdk.AiCodeReview`
- SHA-256：`52767ee3be2cadeb0d88d63d09fafa250f0897dfd529bf1eef32a9e843b04891`
