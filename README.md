# 🚀 MCP Jira Integration (Spring Boot + Spring AI + Ollama)

Backend service built with **Spring Boot**, integrating with the **Jira REST API** and powered by **Spring AI + Ollama** for natural language tool execution.

The project follows a modular architecture inspired by **Hexagonal Architecture** and evolves toward a lightweight **MCP-style AI Tool Server**.

---

# 🧠 Overview

This application allows:

- 📥 Retrieve Jira issues by project
- 📤 Create Jira issues programmatically
- 🔌 Expose functionality via REST endpoints
- 🧩 Execute MCP-style tools
- 🤖 Use natural language prompts to trigger tools automatically
- 🧠 Run AI locally with Ollama (no OpenAI billing required)

---

# 🏗️ Architecture

```text
com.joaoborges.mcpjira
├── application        # Business logic (JiraService)
├── domain
│   ├── model         # Core domain models
│   └── port          # Interfaces / ports
├── infrastructure
│   └── jira          # Jira REST API integration
├── mcp
│   ├── tool          # MCP-style tools + registry
│   └── ai            # Spring AI integration
├── config            # Configuration
```

---

# ⚙️ Requirements

- Java 17
- Maven 3+
- Ollama installed locally
- Jira Cloud account + API token

---

# 🧠 Ollama Setup

Install Ollama:

```bash
brew install ollama
```

Start Ollama:

```bash
ollama serve
```

Pull a model:

```bash
ollama pull llama3
```

Test locally:

```bash
ollama run llama3
```

---

# ⚙️ Environment Variables

Set your Jira credentials:

```bash
export JIRA_BASE=https://your-domain.atlassian.net
export JIRA_EMAIL=your-email
export JIRA_TOKEN=your-jira-api-token
export JIRA_PROJECT_KEY=SCRUM
```

---

# ⚙️ application.properties

```properties
spring.application.name=mcp-jira

# Jira
jira.base-url=${JIRA_BASE}
jira.email=${JIRA_EMAIL}
jira.token=${JIRA_TOKEN}

# Ollama
spring.ai.ollama.base-url=http://localhost:11434
spring.ai.ollama.chat.options.model=llama3
```

---

# 🧪 Run Locally

```bash
mvn spring-boot:run
```

Application runs on:

```text
http://localhost:8080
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

## Available Tools

- `list_issues`
- `create_issue`

---

## List Tools

```bash
curl http://localhost:8080/mcp/tools
```

Example response:

```json
[
  {
    "name": "create_issue",
    "description": "Creates a Jira issue in a given project.",
    "inputSchema": {
      "summary": "Short issue title",
      "projectKey": "Jira project key, for example SCRUM",
      "description": "Detailed issue description"
    }
  },
  {
    "name": "list_issues",
    "description": "Lists Jira issues for a given project.",
    "inputSchema": {
      "projectKey": "Jira project key, for example SCRUM"
    }
  }
]
```

---

# 🔧 Direct Tool Execution

## List Issues

```bash
curl -X POST http://localhost:8080/mcp/execute \
  -H "Content-Type: application/json" \
  -d '{
    "toolName": "list_issues",
    "arguments": {
      "projectKey": "SCRUM"
    }
  }'
```

---

## Create Issue

```bash
curl -X POST http://localhost:8080/mcp/execute \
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

# 🤖 AI-Powered Tool Execution (Spring AI + Ollama)

The application can interpret natural language prompts and automatically select the correct tool.

## Example: Create Ticket from Prompt

```bash
curl -X POST http://localhost:8080/mcp/ai/execute \
  -H "Content-Type: application/json" \
  -d '{
    "prompt": "Create a ticket saying login validation is broken"
  }'
```

Example response:

```json
{
  "toolName": "create_issue",
  "result": {
    "key": "SCRUM-10"
  }
}
```

---

## Example: List Issues from Prompt

```bash
curl -X POST http://localhost:8080/mcp/ai/execute \
  -H "Content-Type: application/json" \
  -d '{
    "prompt": "List all issues in SCRUM"
  }'
```

---

# 🧠 Current Capabilities

The AI layer currently:

- Reads tool metadata dynamically
- Chooses the appropriate tool
- Extracts parameters from prompts
- Executes Jira actions automatically
- Runs fully locally with Ollama

---

# 🚀 Next Steps

- Add more Jira tools
  - update_issue
  - assign_issue
  - transition_issue
  - add_comment

- Add multiple AI providers
  - OpenAI
  - Ollama
  - Taiga adapter

- Improve AI reasoning
- Add conversational memory
- Add autonomous agent workflows
- Expose as a real MCP Server

---

# ✅ Current Status

Implemented and working:

- ✅ Jira REST integration
- ✅ Hexagonal architecture
- ✅ Tool registry
- ✅ Tool metadata
- ✅ Spring AI integration
- ✅ Ollama local LLM
- ✅ Natural language → tool execution
- ✅ Real Jira issue creation via AI

---