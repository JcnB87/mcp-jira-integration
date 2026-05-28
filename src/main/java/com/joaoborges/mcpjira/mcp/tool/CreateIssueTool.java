package com.joaoborges.mcpjira.mcp.tool;

import com.joaoborges.mcpjira.application.JiraService;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class CreateIssueTool implements Tool {

    private final JiraService jiraService;

    public CreateIssueTool(JiraService jiraService) {
        this.jiraService = jiraService;
    }

    @Override
    public String name() {
        return "create_issue";
    }

    @Override
    public ToolMetadata metadata() {
        return new ToolMetadata(
                name(),
                "Creates a Jira issue in a given project.",
                Map.of(
                        "projectKey", "Jira project key, for example SCRUM",
                        "summary", "Short issue title",
                        "description", "Detailed issue description"
                )
        );
    }

    @Override
    public ToolResponse execute(ToolRequest request) {
        Map<String, Object> args = request.getArguments();

        String projectKey = (String) args.getOrDefault("projectKey", "SCRUM");
        String summary = (String) args.get("summary");
        String description = (String) args.get("description");

        String issueKey = jiraService.createIssue(projectKey, summary, description);

        return new ToolResponse(name(), Map.of("key", issueKey));
    }
}