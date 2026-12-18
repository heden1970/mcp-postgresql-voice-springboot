---
name: mcp-postgres-voice-health
description: Verify the local mcp-postgresql-voice-springboot health endpoint at http://127.0.0.1:8083/health without modifying or restarting the application.
---

Check `http://127.0.0.1:8083/health`.

Use a host-side browser or HTTP client when available. Otherwise run:

```sh
curl -sS --max-time 5 -w '\nHTTP_STATUS:%{http_code}\n' http://127.0.0.1:8083/health
```

Report healthy only when the response is HTTP 200 and contains `{"status":"UP"}`. Do not restart or modify the application. A connection failure means this environment could not verify the endpoint.
