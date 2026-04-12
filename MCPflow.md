🔄 Request Flow (End-to-End)

When executing a tool via cURL, the request flows through multiple layers before reaching Jira.

```bash
curl -X POST "http://localhost:8080/mcp/execute" \
  -H "Content-Type: application/json" \
  -d '{
    "toolName": "create_issue",
    "arguments": {
      "projectKey": "SCRUM",
      "summary": "Created via Tool Registry",
      "description": "Testing MCP-style execution"
    }
  }'
```

1. HTTP Request

The request is sent to: /mcp/execute

2. Controller Layer
   - McpToolController receives the request
   - Parses ToolRequest (toolName + arguments)

3. Tool Registry
   - ToolRegistry looks up the tool by name: create_issue
   
   - Delegates execution to the correct tool

4. Tool Execution

CreateIssueTool extracts:
    - projectKey
    - summary
    - description

5. Application Layer
   - JiraService orchestrates the business logic
   - Calls Jira REST API: POST /rest/api/3/issue

6. Infrastructure Layer
   - JiraRestGateway builds the request payload
   - Calls Jira REST API: POST /rest/api/3/issue

7. Jira System
   - Jira creates the issue
   - Returns a generated key:
```json
{
  "key": "SCRUM-8"
}
```

8. Response Propagation

Response flows back through the layers: Gateway → Service → Tool → Controller

9. Final Response

```json
{
  "toolName": "create_issue",
  "result": {
    "key": "SCRUM-8"
  }
}
```

---------------------------------------------------------------------------------------------
🧠 Key Insight

This flow demonstrates a clean separation of concerns:

Controller → handles HTTP
Registry → resolves tools dynamically
Tool layer → defines actions
Application layer → business logic
Infrastructure layer → external API integration

----------------------------------------------------------------------------------------------
🧭 Architecture & Execution Flow

This diagram illustrates how a tool request flows through the system from client to Jira and back.

┌───────────────────────────┐
│        Client (cURL)      │
│   POST /mcp/execute       │
└─────────────┬─────────────┘
              │
              ▼
┌───────────────────────────┐
│   McpToolController       │
│  - Receives HTTP request  │
│  - Parses ToolRequest     │
└─────────────┬─────────────┘
              │
              ▼
┌───────────────────────────┐
│      ToolRegistry         │
│  - Resolves tool by name  │
│  - e.g. "create_issue"    │
└─────────────┬─────────────┘
              │
              ▼
┌───────────────────────────┐
│     CreateIssueTool       │
│  - Extracts arguments     │
│  - Calls JiraService      │
└─────────────┬─────────────┘
              │
              ▼
┌───────────────────────────┐
│       JiraService         │
│  - Business logic layer   │
│  - Orchestrates request   │
└─────────────┬─────────────┘
              │
              ▼
┌───────────────────────────┐
│    JiraRestGateway        │
│  - Builds API payload     │
│  - Calls Jira REST API    │
└─────────────┬─────────────┘
              │
              ▼
┌───────────────────────────┐
│        Jira Cloud         │
│  POST /rest/api/3/issue   │
│  - Creates issue          │
│  - Returns key            │
└─────────────┬─────────────┘
              │
              ▼
┌───────────────────────────┐
│       Response Flow       │
│ Gateway → Service → Tool  │
│ → Controller → Client     │
└───────────────────────────┘