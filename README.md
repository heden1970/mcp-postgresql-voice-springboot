# MCP PostgreSQL Voice Spring Boot

[English](#english) | [简体中文](#中文)

## English

A Spring Boot project for learning and demos. It uses MCP tools and a web page to operate on a PostgreSQL `test` table, with Chinese and English browser voice input.

### Features

- MCP Streamable HTTP server with tools to list, insert, delete, and update rows.
- Thymeleaf page that displays the current table contents and accepts natural-language commands.
- Ollama converts natural-language commands into a limited set of table operations. The default model is `llama3.2:3b`.
- Browser voice input using the Web Speech API, with Chinese and English recognition options.
- Health check at `GET /health`.

### Requirements

- Java 21
- Maven 3.9 or later
- Docker Compose for the sample PostgreSQL database, or a compatible database you provide
- Ollama and `llama3.2:3b` for the web page's natural-language feature. Model inference is not required when using the MCP database tools directly.

### Quick start

Start PostgreSQL from the project root:

```sh
docker compose up -d db
```

For natural-language commands on the web page, make sure Ollama is running (launch the Ollama desktop app or run `ollama serve` in a separate terminal), then download the model:

```sh
ollama pull llama3.2:3b
```

Start the application:

```sh
mvn spring-boot:run
```

Open the page and endpoints:

| Purpose | URL |
| --- | --- |
| Web page | http://127.0.0.1:8083/ |
| Health check | http://127.0.0.1:8083/health |
| MCP Streamable HTTP | http://127.0.0.1:8083/mcp |

At startup, the application creates the `test(id, name)` table if it does not exist. The sample database is intended for local learning only. Override the database connection with the `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` environment variables. Override the Ollama URL and model with `OLLAMA_BASE_URL` and `OLLAMA_MODEL`.

For more details, see the [architecture and tools](docs/ARCHITECTURE.md), [testing guide](docs/TESTING.md), and [GitHub upload guide](docs/GITHUB.md).

### Note

This is a local demo and does not provide user authentication. Do not expose it to the public internet or commit real database credentials to GitHub. Voice recognition is provided by the browser, so availability depends on the browser and its speech service.

---

## 中文

一个用于学习和演示的 Spring Boot 项目：通过 MCP 工具和网页操作 PostgreSQL `test` 表，并提供中英文浏览器语音输入。

## 功能

- MCP Streamable HTTP 服务，提供查询、插入、删除和修改工具。
- Thymeleaf 页面显示当前表数据，支持自然语言命令。
- Ollama 将自然语言解析为受限的表操作；默认模型为 `llama3.2:3b`。
- 浏览器 Web Speech API 语音输入，支持中文和英文识别。
- `GET /health` 健康检查。

## 环境要求

- Java 21
- Maven 3.9 或更新版本
- Docker Compose（用于启动示例 PostgreSQL），或自行准备兼容数据库
- Ollama 和 `llama3.2:3b`（网页自然语言功能需要；单独使用 MCP 数据库工具时不需要模型推理）

## 快速开始

在项目根目录启动 PostgreSQL：

```sh
docker compose up -d db
```

如需网页的自然语言功能，先确保 Ollama 正在运行（例如启动 Ollama 桌面应用，或在单独终端运行 `ollama serve`），再下载模型：

```sh
ollama pull llama3.2:3b
```

启动应用：

```sh
mvn spring-boot:run
```

访问页面和接口：

| 用途 | 地址 |
| --- | --- |
| 网页 | http://127.0.0.1:8083/ |
| 健康检查 | http://127.0.0.1:8083/health |
| MCP Streamable HTTP | http://127.0.0.1:8083/mcp |

启动时会自动创建 `test(id, name)` 表。示例数据库只适合本机学习使用。连接参数可通过 `DB_URL`、`DB_USERNAME` 和 `DB_PASSWORD` 环境变量覆盖；Ollama 地址和模型可分别用 `OLLAMA_BASE_URL` 和 `OLLAMA_MODEL` 覆盖。

详细说明见 [架构与工具](docs/ARCHITECTURE.md)、[测试指南](docs/TESTING.md) 和 [GitHub 上传指南](docs/GITHUB.md)。

## 注意

这是本地演示程序，没有用户身份验证。请勿将它暴露到公网，也不要把真实数据库凭据提交到 GitHub。语音识别能力由浏览器提供，是否可用取决于浏览器及其语音服务。
