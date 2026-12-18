---
name: mcp-postgres-voice-health
description: Verify the local mcp-postgresql-voice-springboot health endpoint at http://127.0.0.1:8083/health without modifying or restarting the application.
---

## English

Check `http://127.0.0.1:8083/health`.

Use a host-side browser or HTTP client when available. Otherwise run:

```sh
curl -sS --max-time 5 -w '\nHTTP_STATUS:%{http_code}\n' http://127.0.0.1:8083/health
```

Report healthy only when the response is HTTP 200 and contains `{"status":"UP"}`. Do not restart or modify the application. A connection failure means this environment could not verify the endpoint.

## 中文

检查 `http://127.0.0.1:8083/health`。

如果可以使用用户本机浏览器或 HTTP 客户端，优先使用它；否则运行：

```sh
curl -sS --max-time 5 -w '\nHTTP_STATUS:%{http_code}\n' http://127.0.0.1:8083/health
```

只有响应为 HTTP 200 且包含 `{"status":"UP"}` 时才报告健康。不要重启或修改应用。连接失败表示当前执行环境无法验证该接口。
