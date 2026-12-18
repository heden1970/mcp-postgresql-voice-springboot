# Uploading to GitHub / 上传到 GitHub

[English](#english) | [简体中文](#中文)

## English

### Before uploading

The project's `.gitignore` excludes Maven build output, personal IDE files, historical `note*.txt` files, and `.env` files. Before committing, review the staged files and make sure they contain no real passwords, access tokens, personal data, or machine-specific configuration.

### Create a GitHub repository

1. Sign in to GitHub and choose **New repository**.
2. A suggested repository name is `mcp-postgresql-voice-springboot`.
3. Choose **Public** or **Private**.
4. Do not select options to initialize a README, `.gitignore`, or license because these files are already present locally.

### Push from the project directory

In a terminal, go to the project directory:

```sh
cd /Users/haidongzheng/codex-test/agent/mcp-postgresql-voice-springboot
```

Review the files, then create the initial commit and push:

```sh
git init
git status --short
git add .
git status --short
git diff --cached
git commit -m "Prepare MCP PostgreSQL voice demo"
git branch -M main
git remote add origin https://github.com/YOUR_GITHUB_NAME/mcp-postgresql-voice-springboot.git
git push -u origin main
```

Replace `YOUR_GITHUB_NAME` with your GitHub username. If you chose a different repository name, update the URL accordingly. GitHub does not accept your account password for HTTPS Git operations. Authenticate in the browser, use GitHub CLI, or enter a personal access token when prompted. Never put the token in a repository file or commit history.

If an `origin` remote is already configured, inspect it first:

```sh
git remote -v
```

Then use `git remote set-url origin <repository-url>` to update it instead of adding a duplicate remote.

### Push later changes

```sh
git add .
git diff --cached
git commit -m "Describe your change"
git push
```

If you accidentally commit a real credential, deleting it in a later commit does not remove it from earlier history. Revoke or rotate the credential immediately and follow GitHub's instructions for cleaning repository history.

---

## 中文

### 上传前

本项目的 `.gitignore` 会排除 Maven 构建目录、个人 IDE 配置、历史 `note*.txt` 和 `.env` 文件。上传前仍建议检查待提交文件，确保没有真实密码、访问令牌、个人数据或本机专属配置。

### 创建 GitHub 仓库

1. 登录 GitHub，选择 **New repository**。
2. 仓库名可用 `mcp-postgresql-voice-springboot`。
3. 选择 Public 或 Private。
4. 创建时不要勾选自动添加 README、`.gitignore` 或 License，因为本地项目已有这些文件。

### 从项目目录推送

在终端进入项目目录：

```sh
cd /Users/haidongzheng/codex-test/agent/mcp-postgresql-voice-springboot
```

先检查文件，再创建提交：

```sh
git init
git status --short
git add .
git status --short
git diff --cached
git commit -m "Prepare MCP PostgreSQL voice demo"
git branch -M main
git remote add origin https://github.com/YOUR_GITHUB_NAME/mcp-postgresql-voice-springboot.git
git push -u origin main
```

把 `YOUR_GITHUB_NAME` 替换为自己的 GitHub 用户名。如果 GitHub 仓库使用了不同名称，也相应修改 URL。GitHub 不接受账户密码作为 Git HTTPS 密码；按提示使用浏览器登录、GitHub CLI，或个人访问令牌。不要把令牌写进仓库文件或提交历史。

如果本地已经添加过 `origin`，先查看：

```sh
git remote -v
```

再用 `git remote set-url origin <仓库地址>` 更新远程地址，避免重复添加。

### 后续更新

```sh
git add .
git diff --cached
git commit -m "Describe your change"
git push
```

如果意外提交了真实凭据，单纯在新提交中删除文件并不能清除旧提交记录。应立即更换该凭据，并按 GitHub 文档清理仓库历史。
