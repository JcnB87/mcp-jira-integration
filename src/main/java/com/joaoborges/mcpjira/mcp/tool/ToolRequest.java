package com.joaoborges.mcpjira.mcp.tool;

import java.util.Map;

public class ToolRequest {

    private String toolName;
    private Map<String, Object> arguments;

    public ToolRequest() {
    }

    public ToolRequest(String toolName, Map<String, Object> arguments) {
        this.toolName = toolName;
        this.arguments = arguments;
    }

    public String getToolName() {
        return toolName;
    }

    public void setToolName(String toolName) {
        this.toolName = toolName;
    }

    public Map<String, Object> getArguments() {
        return arguments;
    }

    public void setArguments(Map<String, Object> arguments) {
        this.arguments = arguments;
    }
}