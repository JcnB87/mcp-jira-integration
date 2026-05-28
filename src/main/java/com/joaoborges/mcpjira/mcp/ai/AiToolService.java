package com.joaoborges.mcpjira.mcp.ai;

import com.joaoborges.mcpjira.mcp.tool.ToolRegistry;
import com.joaoborges.mcpjira.mcp.tool.ToolRequest;
import com.joaoborges.mcpjira.mcp.tool.ToolResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class AiToolService {

    private final ChatClient chatClient;
    private final ToolRegistry toolRegistry;

    public AiToolService(ChatClient.Builder chatClientBuilder, ToolRegistry toolRegistry) {
        this.chatClient = chatClientBuilder.build();
        this.toolRegistry = toolRegistry;
    }

    public ToolResponse executeFromPrompt(String prompt) {
        String systemPrompt = """
                You are an assistant that converts user requests into Jira tool executions.

                Available tools:
                - create_issue: Creates a Jira issue. Requires projectKey, summary, description.
                - list_issues: Lists Jira issues. Requires projectKey.

                Rules:
                - Return ONLY valid JSON.
                - Do not include markdown.
                - Do not include explanations.
                - Use projectKey SCRUM unless another project key is explicitly mentioned.
                - If the user asks to create, open, add or register a ticket, use create_issue.
                - If the user asks to list, show, retrieve or see tickets, use list_issues.

                JSON format:
                {
                  "toolName": "create_issue",
                  "arguments": {
                    "projectKey": "SCRUM",
                    "summary": "Short issue title",
                    "description": "Detailed issue description"
                  }
                }
                """;

        AiToolSelection selection = chatClient.prompt()
                .system(systemPrompt)
                .user(prompt)
                .call()
                .entity(AiToolSelection.class);

        ToolRequest request = new ToolRequest(
                selection.getToolName(),
                selection.getArguments()
        );

        return toolRegistry.execute(request);
    }
}