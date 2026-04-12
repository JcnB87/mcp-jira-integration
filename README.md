# 🚀 MCP Jira Integration (Spring Boot)

This project demonstrates a backend service built with **Spring Boot** that integrates with the **Jira REST API** using a clean, modular structure inspired by **Hexagonal Architecture**.

The goal is to expose Jira capabilities (like listing and creating issues) through a local API, preparing the foundation for future **MCP (Model Context Protocol) tools**.

---

## 🧠 Overview

The application connects to Jira and allows:

- 📥 Retrieve issues from a project
- 📤 Create new issues programmatically
- 🔌 Expose these operations via REST endpoints
- 🧱 Maintain a clean separation between domain, application, and infrastructure

---

## 🏗️ Architecture

The project follows a simplified **hexagonal architecture

com.joaoborges.mcpjira
├── application # Business logic (JiraService)
├── domain
│ ├── model # Core domain models (JiraIssue)
│ └── port # Interfaces (JiraGateway)
├── infrastructure
│ └── jira # External integration (REST client)
├── config # Configuration (JiraProperties)


---

## ⚙️ Configuration

The application uses environment variables:

```bash
JIRA_BASE=https://your-domain.atlassian.net
JIRA_EMAIL=your-email
JIRA_TOKEN=your-api-token
JIRA_PROJECT_KEY=SCRUM

---

🔌 API Endpoints
📥 Get Jira Issues
GET /test/issues?projectKey=SCRUM

Example Response
[
  {
    "key": "SCRUM-5",
    "summary": "MCP Test Issue",
    "status": "To Do"
  },
  {
    "key": "SCRUM-3",
    "summary": "Task 3",
    "status": "In Progress"
  }
]
---
📤 Create Jira Issue
POST /api/jira/issues?projectKey=SCRUM

Request Body
{
  "summary": "Created from Spring endpoint",
  "description": "Testing create issue through backend"
}

Example Response
SCRUM-6
---
🧪 How to Run
mvn spring-boot:run

Then access:

http://localhost:8080/test/issues?projectKey=SCRUM