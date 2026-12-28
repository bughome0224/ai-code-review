# ai-code-review

基于 DeepSeek 的自动化代码评审工具。它读取目标仓库最近一次提交的 diff，生成 Markdown 格式的评审意见，将报告归档到独立的 Git 日志仓库，并通过微信公众号模板消息发送报告链接。

## 功能

- **AI 代码评审**：调用 DeepSeek Chat Completions API，对 `git diff` 内容进行评审。
- **报告归档**：将评审结果写入日志仓库的 `YYYY-MM-DD/<项目>-<分支>-<作者>-<时间戳>.md`，并自动提交、推送。
- **微信通知**：发送包含项目名称、分支名称、提交者、提交信息和报告链接的模板消息。
- **CI 集成**：内置 GitHub Actions 工作流，在向 `master` 分支 push 或 pull request 时自动触发评审。
- **可执行 JAR**：通过 Maven Shade 打包为包含全部依赖的 fat JAR。

## 工作流程

1. 从当前目录读取最近一次提交，并获取它的 diff。
2. 将 diff 发送给 DeepSeek，生成 Markdown 格式的评审意见。
3. 克隆日志仓库，在对应日期目录下写入报告，然后提交并推送。
4. 通过微信公众号模板消息发送报告链接。

## 环境要求

- JDK 21。
- Git CLI，并确保 `git` 命令在 `PATH` 中。
- 待评审仓库至少有两次提交，否则无法解析 `HEAD^`。
- 本地构建时需要 Maven。
- 能够访问 DeepSeek API、GitHub 和微信 API。
- 一个独立的 Git 日志仓库，以及对该仓库具有读写权限的访问令牌。
- 一个支持模板消息的微信公众号，或[微信公众平台测试号](https://mp.weixin.qq.com/debug/cgi-bin/sandboxinfo?action=showinfo&t=sandbox/index)。

## 构建

在项目根目录执行：

```bash
mvn clean package
```

构建完成后会生成可执行文件 `target/ai-code-review-1.0.jar`。该 JAR 不接收命令行参数，所有配置都通过环境变量传入。

## 配置环境变量

以下变量均为必填项；任意一项缺失或为空时，程序会以 `value is null` 启动失败。

| 变量                 | 说明                                                                                                                                              |
| -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------- |
| `LOG_REPO_URL`       | 评审报告日志仓库地址，例如 `https://github.com/<owner>/<repo>`，不要带 `.git` 后缀。日志仓库的默认分支应为 `master`，报告访问链接固定指向该分支。 |
| `REPO_TOKEN`         | 访问日志仓库的 GitHub Token，需要具备读取和推送权限。                                                                                             |
| `COMMIT_PROJECT`     | 项目名称，用于报告文件名和通知消息。                                                                                                              |
| `COMMIT_BRANCH`      | 分支名称，用于报告文件名和通知消息。                                                                                                              |
| `COMMIT_AUTHOR`      | 提交者，用于报告文件名和通知消息；工作流中格式为 `Name <email>`。                                                                                 |
| `COMMIT_MESSAGE`     | 提交信息，用于通知消息；工作流中取提交标题。                                                                                                      |
| `DEEPSEEK_API_KEY`   | DeepSeek API Key。                                                                                                                                |
| `WEIXIN_APPID`       | 微信公众号 AppID。                                                                                                                                |
| `WEIXIN_SECRET`      | 微信公众号 AppSecret。                                                                                                                            |
| `WEIXIN_TOUSER`      | 接收通知的微信用户 OpenID。                                                                                                                       |
| `WEIXIN_TEMPLATE_ID` | 微信模板消息 ID。                                                                                                                                 |

### 日志仓库

程序会把 `LOG_REPO_URL` 指向的仓库克隆到当前工作目录下的 `repo/`，再创建报告并推送到日志仓库。运行前请确保当前目录下没有名为 `repo` 的同名目录。

### 微信模板

模板消息需要包含以下数据字段，模板占位符名称应与字段名一致：

- `repo_name`：项目名称
- `branch_name`：分支名称
- `commit_author`：提交者
- `commit_message`：提交信息

报告链接通过模板消息的 `url` 字段传入，不需要额外配置数据字段。

## 本地运行

先完成构建并准备日志仓库，然后在**待评审的 Git 仓库根目录**执行下面的命令。程序评审的是当前工作目录所属仓库的最近一次提交，与 JAR 所在位置无关。

```bash
export LOG_REPO_URL="https://github.com/your-name/code-review-logs"
export REPO_TOKEN="your_github_token"
export COMMIT_PROJECT="ai-code-review"
export COMMIT_BRANCH="$(git branch --show-current)"
export COMMIT_AUTHOR="$(git log -1 --pretty=format:'%an <%ae>')"
export COMMIT_MESSAGE="$(git log -1 --pretty=format:'%s')"
export DEEPSEEK_API_KEY="your_deepseek_api_key"
export WEIXIN_APPID="your_weixin_appid"
export WEIXIN_SECRET="your_weixin_secret"
export WEIXIN_TOUSER="your_openid"
export WEIXIN_TEMPLATE_ID="your_template_id"

java -jar /path/to/ai-code-review/target/ai-code-review-1.0.jar
```

执行成功后，日志仓库中会新增一份 Markdown 评审报告，微信中会收到带有报告链接的模板消息。

## GitHub Actions 自动评审

仓库已提供工作流 [main-remote-jar.yml](.github/workflows/main-remote-jar.yml)：

- 触发方式：向 `master` 分支 push 或发起 pull request 时自动执行。
- 检出代码时使用 `fetch-depth: 2`，确保能够获取最近一次提交的父提交。
- 自动生成项目名称、分支名称、提交者和提交信息，并传入运行时环境。
- 从 [Latest Release](https://github.com/bughome0224/ai-code-review/releases/latest) 自动下载最新正式版的可执行 JAR 后执行评审，不会编译当前仓库源码。

使用前，请在 Git 仓库的 **Settings → Secrets and variables → Actions** 中配置以下 Secrets：`LOG_REPO_URL`、`REPO_TOKEN`、`DEEPSEEK_API_KEY`、`WEIXIN_APPID`、`WEIXIN_SECRET`、`WEIXIN_TOUSER`、`WEIXIN_TEMPLATE_ID`。其余 `COMMIT_*` 变量由工作流生成。

要在其他仓库启用自动评审，可以将该工作流复制到目标仓库的 `.github/workflows/`，并在目标仓库中配置同一组 Secrets。发布新版本时只需创建新的 Release 并上传 `ai-code-review-1.0.jar`，工作流会自动使用最新正式版本，无需修改工作流；如果发布资产的名称发生变化，则需要同步更新下载地址中的文件名。

## 注意事项

- 当前只评审最近一次提交，不会汇总一次 push 或 pull request 中的全部提交。
- `COMMIT_BRANCH` 会直接写入报告文件名。分支名包含 `/` 时（例如 `feature/xxx` 或 PR 事件生成的 `refs/pull/...`）无法归档；如需支持这类分支或 pull request，请先将分支名中的 `/` 替换为 `-`。
- 当前版本固定使用 `deepseek-flash` 模型，开启思考模式，`reasoning_effort=high`，DeepSeek Base URL 为 `https://api.deepseek.com`，不提供环境变量覆盖。
- 评审主流程会捕获异常并记录 `ai code review exec error`，但进程仍正常结束；Actions 显示成功不一定代表报告已经生成，请结合日志或微信通知确认结果。

## 排查

| 现象                                 | 排查方向                                                                                             |
| ------------------------------------ | ---------------------------------------------------------------------------------------------------- |
| 启动时报 `value is null`             | 检查 11 个必填环境变量是否都已设置且不为空。                                                         |
| 报 `Failed to get diff`              | 确认当前目录是 Git 仓库根目录，且仓库至少有两个提交；浅克隆时需像工作流一样拉取足够的历史记录。      |
| 克隆日志仓库失败                     | 确认当前目录下不存在 `repo/`，并检查 `LOG_REPO_URL` 是否多写了 `.git`、`REPO_TOKEN` 是否有推送权限。 |
| 日志出现 `ai code review exec error` | 根据异常堆栈检查 DeepSeek 额度与网络、日志仓库权限、微信模板配置以及提交元信息。                     |
