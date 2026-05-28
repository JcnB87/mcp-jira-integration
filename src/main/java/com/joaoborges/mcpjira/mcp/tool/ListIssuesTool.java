package com.joaoborges.mcpjira.mcp.tool;

import com.joaoborges.mcpjira.application.JiraService;
import com.joaoborges.mcpjira.domain.model.JiraIssue;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class ListIssuesTool implements Tool {

    private final JiraService jiraService;

    public ListIssuesTool(JiraService jiraService) {
        this.jiraService = jiraService;
    }

    @Override
    public String name() {
        return "list_issues";
    }

    @Override
    public ToolResponse execute(ToolRequest request) {
        Map<String, Object> args = request.getArguments();
        String projectKey = (String) args.getOrDefault("projectKey", "SCRUM");

        List<JiraIssue> issues = jiraService.getIssues(projectKey);
        return new ToolResponse(name(), issues);
    }

    @Override
    public ToolMetadata metadata() {
        return new ToolMetadata(
                name(),
                "Lists Jira issues for a given project.",
                Map.of(
                        "projectKey", "Jira project key, for example SCRUM"
                )
        );
    }
}