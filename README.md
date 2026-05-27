# 🚀 MCP Jira Integration (Spring Boot)

Backend service built with **Spring Boot** integrating with the **Jira REST API**, following a modular design inspired by **Hexagonal Architecture** and evolving towards **MCP-style tools** and **AI-driven tool execution**.

---

# 🧠 Overview

This application allows:

- 📥 Retrieve Jira issues by project
- 📤 Create Jira issues programmatically
- 🔌 Expose functionality via REST endpoints
- 🧩 Execute actions via MCP-style tools
- 🤖 Execute tools from natural language prompts

---

# 🏗️ Architecture

The project follows a simplified hexagonal structure:

```text
com.joaoborges.mcpjira
├── application        # Business logic (JiraService)
├── domain
│   ├── model          # Core domain models (JiraIssue)
│   └── port           # Interfaces (JiraGateway)
├── infrastructure
│   └── jira           # External integration (REST client)
├── mcp
│   ├── tool           # MCP-style tools + registry
│   └── ai             # AI prompt execution layer
├── config             # Configuration
```

---

# ⚙️ Configuration

Set environment variables:

```bash
JIRA_BASE=https://your-domain.atlassian.net
JIRA_EMAIL=your-email
JIRA_TOKEN=your-api-token
JIRA_PROJECT_KEY=SCRUM
```

---

# 🔌 REST API

## Get Jira Issues

```http
GET /test/issues?projectKey=SCRUM
```

---

## Create Jira Issue

```http
POST /api/jira/issues?projectKey=SCRUM
```

Request:

```json
{
  "summary": "Created from Spring endpoint",
  "description": "Testing create issue through backend"
}
```

---

# 🧰 MCP-Style Tools

## Available tools

- `list_issues`
- `create_issue`

---

## List tools

```bash
curl "http://localhost:8080/mcp/tools"
```

Response:

```json
["create_issue","list_issues"]
```

---

# 🔧 Tool Execution (cURL)

## List issues

```bash
curl -X POST "http://localhost:8080/mcp/execute" \
  -H "Content-Type: application/json" \
  -d '{
    "toolName": "list_issues",
    "arguments": {
      "projectKey": "SCRUM"
    }
  }'
```

---

## Create issue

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

---

# 🤖 AI Prompt Execution

The project now supports natural language → tool execution.

Example:

```bash
curl -X POST http://localhost:8080/mcp/ai/execute \
  -H "Content-Type: application/json" \
  -d '{
    "prompt": "Create a ticket saying login validation is broken"
  }'
```

Response:

```json
{
  "toolName": "create_issue",
  "result": {
    "key": "SCRUM-8"
  }
}
```

---

## Supported Prompt Behaviors

### Create Jira issue

Example prompt:

```text
Create a ticket saying login validation is broken
```

---

### List Jira issues

Example prompt:

```text
List all issues in SCRUM
```

---

# 🔄 Request Flow (End-to-End)

When executing a tool via cURL, the request flows through multiple layers before reaching Jira.

## Example request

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

---

# 🧭 Flow Breakdown

## HTTP Request

The request is sent to:

```text
/mcp/execute
```

---

## Controller Layer

`McpToolController` receives the request and parses:

- `toolName`
- `arguments`

---

## Tool Registry

`ToolRegistry` dynamically resolves the tool:

```text
create_issue
```

and delegates execution to the correct implementation.

---

## Tool Execution

`CreateIssueTool` extracts:

- `projectKey`
- `summary`
- `description`

---

## Application Layer

`JiraService` orchestrates the business logic.

---

## Infrastructure Layer

`JiraRestGateway`:

- builds the Jira payload
- performs the HTTP call

```http
POST /rest/api/3/issue
```

---

## Jira System

Jira creates the issue and returns:

```json
{
  "key": "SCRUM-8"
}
```

---

## Response Propagation

The response flows back through:

```text
Gateway → Service → Tool → Controller
```

---

## Final Response

```json
{
  "toolName": "create_issue",
  "result": {
    "key": "SCRUM-8"
  }
}
```

---

# 🧠 End-to-End Execution Diagram

```text
                    ┌─────────────────────┐
                    │      cURL / UI      │
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │  McpToolController  │
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │    ToolRegistry     │
                    └──────────┬──────────┘
                               │
               ┌───────────────┴───────────────┐
               │                               │
               ▼                               ▼
    ┌─────────────────────┐        ┌─────────────────────┐
    │   CreateIssueTool   │        │    ListIssuesTool   │
    └──────────┬──────────┘        └──────────┬──────────┘
               │                               │
               └───────────────┬───────────────┘
                               ▼
                    ┌─────────────────────┐
                    │     JiraService     │
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │   JiraRestGateway   │
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │      Jira REST      │
                    │       API           │
                    └─────────────────────┘
```

---

# 🧠 AI Execution Mode

The project currently runs in **AI mock mode**.

Instead of relying on paid LLM APIs, prompts are deterministically mapped into tool executions locally.

This allows:

- local development
- no API costs
- deterministic testing
- offline execution

The architecture is already prepared for future Spring AI provider integration.

---

# 🧪 Run Locally

```bash
mvn spring-boot:run
```

Then open:

```text
http://localhost:8080/test/issues?projectKey=SCRUM
```

---

# 🚀 Current Features

- Jira issue creation
- Jira issue listing
- MCP-style tool abstraction
- Tool registry
- AI prompt execution
- Spring Boot REST API
- Hexagonal-inspired architecture

---

# 🚀 Next Steps

- Integrate real LLM providers
- Dynamic tool selection
- Structured output parsing
- Multi-step agent execution
- Tool capability discovery
- Conversation memory
- Additional Jira operations
    - assignee
    - labels
    - priority
    - transitions
- MCP transport protocol support