package com.joaoborges.mcpjira.mcp.ai;

import com.joaoborges.mcpjira.mcp.tool.ToolRegistry;
import com.joaoborges.mcpjira.mcp.tool.ToolRequest;
import com.joaoborges.mcpjira.mcp.tool.ToolResponse;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class AiToolService {

    private final ToolRegistry toolRegistry;

    public AiToolService(ToolRegistry toolRegistry) {
        this.toolRegistry = toolRegistry;
    }

    public ToolResponse executeFromPrompt(String prompt) {
        ToolRequest request = mapPromptToToolRequest(prompt);
        return toolRegistry.execute(request);
    }

    private ToolRequest mapPromptToToolRequest(String prompt) {
        String normalizedPrompt = prompt.toLowerCase();

        if (normalizedPrompt.contains("list")
                || normalizedPrompt.contains("show")
                || normalizedPrompt.contains("retrieve")) {

            return new ToolRequest(
                    "list_issues",
                    Map.of("projectKey", "SCRUM")
            );
        }

        return new ToolRequest(
                "create_issue",
                Map.of(
                        "projectKey", "SCRUM",
                        "summary", buildSummary(prompt),
                        "description", "Created from AI mock prompt: " + prompt
                )
        );
    }

    private String buildSummary(String prompt) {
        String cleaned = prompt
                .replaceAll("(?i)create a ticket", "")
                .replaceAll("(?i)create ticket", "")
                .replaceAll("(?i)create a jira task", "")
                .replaceAll("(?i)create task", "")
                .trim();

        if (cleaned.isBlank()) {
            return "AI generated Jira issue";
        }

        return cleaned.substring(0, Math.min(cleaned.length(), 80));
    }
}