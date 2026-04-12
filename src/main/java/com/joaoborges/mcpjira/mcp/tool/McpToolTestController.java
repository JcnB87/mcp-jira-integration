package com.joaoborges.mcpjira.mcp.tool;

import com.joaoborges.mcpjira.domain.model.JiraIssue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class McpToolTestController {

    private final ListIssuesTool listIssuesTool;
    private final CreateIssueTool createIssueTool;

    public McpToolTestController(ListIssuesTool listIssuesTool, CreateIssueTool createIssueTool) {
        this.listIssuesTool = listIssuesTool;
        this.createIssueTool = createIssueTool;
    }

    @GetMapping("/mcp/tools/list-issues")
    public List<JiraIssue> listIssues(@RequestParam(defaultValue = "SCRUM") String projectKey) {
        return listIssuesTool.execute(projectKey);
    }

    @PostMapping("/mcp/tools/create-issue")
    public Map<String, String> createIssue(
            @RequestParam(defaultValue = "SCRUM") String projectKey,
            @RequestBody CreateIssuePayload payload
    ) {
        String key = createIssueTool.execute(projectKey, payload.summary(), payload.description());
        return Map.of("key", key);
    }

    public record CreateIssuePayload(String summary, String description) {
    }
}