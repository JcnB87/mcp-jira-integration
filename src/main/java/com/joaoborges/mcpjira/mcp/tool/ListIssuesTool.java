package com.joaoborges.mcpjira.mcp.tool;

import com.joaoborges.mcpjira.application.JiraService;
import com.joaoborges.mcpjira.domain.model.JiraIssue;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ListIssuesTool {

    private final JiraService jiraService;

    public ListIssuesTool(JiraService jiraService) {
        this.jiraService = jiraService;
    }

    public List<JiraIssue> execute(String projectKey) {
        return jiraService.getIssues(projectKey);
    }
}