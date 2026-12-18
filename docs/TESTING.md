# 本地测试指南

## 1. 启动依赖和应用

在项目根目录执行：

```sh
docker compose up -d db
ollama pull llama3.2:3b
mvn spring-boot:run
```

确保 Ollama 服务正在运行。模型下载只需在首次使用或本机尚未缓存该模型时执行。MCP Inspector 测试数据库工具不依赖 Ollama 推理。

## 2. 浏览器测试

打开 <http://127.0.0.1:8083/>。页面会显示 `test` 表内容。可以试试：

- 列出所有数据
- 插入一条名为 Alice 的数据
- 删除 id 为 1 的数据
- 把 id 为 1 的 name 修改为 Bob

写入操作会修改本地 PostgreSQL 数据。语音输入需要浏览器支持 Web Speech API；选择中文或英文后点击语音按钮，确认识别文字，再点击执行。

## 3. 健康检查

打开 <http://127.0.0.1:8083/health>，正常时返回：

```json
{"status":"UP"}
```

## 4. MCP Inspector 测试

在 MCP Inspector 中新增服务器，传输方式选择 **Streamable HTTP**，地址填写：

```text
http://127.0.0.1:8083/mcp
```

连接后打开 Tools，尝试 `list_test_rows`。插入、删除和修改工具会真实改动数据库，请在示例数据库中测试。

## 5. 结束

按运行应用的终端中的 `Ctrl+C` 停止 Spring Boot。停止示例数据库容器：

```sh
docker compose down
```

数据库数据保存在 Docker volume 中。若确实要清除本示例数据，可执行 `docker compose down -v`；该操作会删除此 Compose 项目的数据库卷。
