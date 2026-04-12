# 🚀 MCP Jira Integration (Spring Boot)

Backend service built with **Spring Boot** integrating with the **Jira REST API**, following a modular design inspired by **Hexagonal Architecture** and evolving towards **MCP-style tools**.

---

## 🧠 Overview

This application allows:

* 📥 Retrieve Jira issues by project
* 📤 Create Jira issues programmatically
* 🔌 Expose functionality via REST endpoints
* 🧩 Execute actions via MCP-style tools

---

## 🏗️ Architecture

The project follows a simplified hexagonal structure:

```
com.joaoborges.mcpjira
├── application        # Business logic (JiraService)
├── domain
│   ├── model         # Core domain models (JiraIssue)
│   └── port          # Interfaces (JiraGateway)
├── infrastructure
│   └── jira          # External integration (REST client)
├── mcp.tool          # MCP-style tools + registry
├── config            # Configuration
```

---

## ⚙️ Configuration

Set environment variables:

```bash
JIRA_BASE=https://your-domain.atlassian.net
JIRA_EMAIL=your-email
JIRA_TOKEN=your-api-token
JIRA_PROJECT_KEY=SCRUM
```

---

## 🔌 REST API

### Get Jira Issues

```http
GET /test/issues?projectKey=SCRUM
```

### Create Jira Issue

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

## 🧰 MCP-Style Tools

### Available tools

* `list_issues`
* `create_issue`

### List tools

```bash
curl "http://localhost:8080/mcp/tools"
```

Response:

```json
["create_issue","list_issues"]
```

---

## 🔧 Tool Execution (cURL)

### List issues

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

### Create issue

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

## 🧪 Run Locally

```bash
mvn spring-boot:run
```

Then open:

```text
http://localhost:8080/test/issues?projectKey=SCRUM
```

---

## 🚀 Next Steps

* Integrate Spring AI for natural language → tool execution
* Add structured output parsing
* Extend tools (assignee, labels, priority)
* Connect to an AI agent layer

---
