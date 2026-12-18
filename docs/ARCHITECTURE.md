# Architecture and Workflow / 项目结构与工作流程

[English](#english) | [简体中文](#中文)

## English

### Directory layout

```text
src/main/java/com/example/mcppostgres/
  McpPostgresApplication.java  Spring Boot entry point
  PostgresTools.java           MCP database tools
  TestRepository.java          PostgreSQL queries and updates
  TestPageController.java      Thymeleaf page and natural-language commands
  HealthController.java        /health endpoint
src/main/resources/
  application.properties      Application and environment-variable settings
  schema.sql                   Creates the sample table
  templates/index.html         Web page, voice input, and data display
agents/skills/
  mcp-postgres-voice-health/   Health-check skill for this project
docs/                          Project documentation
compose.yaml                   Local PostgreSQL container
```

### Request flow

```text
MCP client ── /mcp ──> PostgresTools ──> TestRepository ──> PostgreSQL
Browser ── /natural ──> Ollama parses command ──> TestRepository ──> PostgreSQL
Browser voice ── Web Speech API ──> Input field ──> /natural
```

### MCP tools

| Tool | Purpose | Parameters |
| --- | --- | --- |
| `list_test_rows` | List all rows | None |
| `insert_test_row` | Insert one row | `name` |
| `delete_test_row` | Delete one row by ID | `id` |
| `update_test_row` | Update a row's name | `id`, `name` |

The web natural-language endpoint only accepts the `list`, `insert`, `delete`, and `update` operations. It accesses the fixed `test` table using parameterized SQL.

### Configuration

| Environment variable | Default | Description |
| --- | --- | --- |
| `DB_URL` | `jdbc:postgresql://localhost:5432/test` | JDBC connection URL |
| `DB_USERNAME` | `test` | Sample database user |
| `DB_PASSWORD` | `test` | Sample database password |
| `OLLAMA_BASE_URL` | `http://127.0.0.1:11434` | Ollama service URL |
| `OLLAMA_MODEL` | `llama3.2:3b` | Model for natural-language parsing |

The sample database credentials are for local learning only. For deployment, set your own environment variables and use a dedicated database account with limited permissions.

---

## 中文

### 目录

```text
src/main/java/com/example/mcppostgres/
  McpPostgresApplication.java  Spring Boot 启动入口
  PostgresTools.java           MCP 数据库工具
  TestRepository.java          PostgreSQL 查询和更新
  TestPageController.java      Thymeleaf 页面和自然语言命令
  HealthController.java        /health 接口
src/main/resources/
  application.properties      应用和环境变量配置
  schema.sql                   创建示例表
  templates/index.html         网页、语音录入和数据展示
agents/skills/
  mcp-postgres-voice-health/   本项目健康检查 skill
docs/                          项目说明文档
compose.yaml                   本地 PostgreSQL 容器
```

### 请求流程

```text
MCP 客户端 ── /mcp ──> PostgresTools ──> TestRepository ──> PostgreSQL
浏览器 ── /natural ──> Ollama 解析命令 ──> TestRepository ──> PostgreSQL
浏览器语音 ── Web Speech API ──> 输入框 ──> /natural
```

### MCP 工具

| 工具 | 作用 | 参数 |
| --- | --- | --- |
| `list_test_rows` | 查询所有行 | 无 |
| `insert_test_row` | 插入一行 | `name` |
| `delete_test_row` | 按 ID 删除一行 | `id` |
| `update_test_row` | 修改名称 | `id`, `name` |

网页自然语言入口只接受 `list`、`insert`、`delete` 和 `update` 这几类操作，并通过参数化 SQL 访问固定的 `test` 表。

### 配置

| 环境变量 | 默认值 | 说明 |
| --- | --- | --- |
| `DB_URL` | `jdbc:postgresql://localhost:5432/test` | JDBC 连接地址 |
| `DB_USERNAME` | `test` | 示例数据库用户 |
| `DB_PASSWORD` | `test` | 示例数据库密码 |
| `OLLAMA_BASE_URL` | `http://127.0.0.1:11434` | Ollama 服务地址 |
| `OLLAMA_MODEL` | `llama3.2:3b` | 自然语言解析模型 |

演示数据库的默认账号仅用于本机学习。部署时应设置自己的环境变量，并使用独立、权限受限的数据库账号。
