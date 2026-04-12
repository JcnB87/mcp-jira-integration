package com.joaoborges.mcpjira.mcp.tool;

import com.joaoborges.mcpjira.application.JiraService;
import org.springframework.stereotype.Component;

@Component
public class CreateIssueTool {

    private final JiraService jiraService;

    public CreateIssueTool(JiraService jiraService) {
        this.jiraService = jiraService;
    }

    public String execute(String projectKey, String summary, String description) {
        return jiraService.createIssue(projectKey, summary, description);
    }
}