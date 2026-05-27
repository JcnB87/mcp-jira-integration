package com.joaoborges.mcpjira.mcp.tool;

public class ToolResponse {

    private String toolName;
    private Object result;

    public ToolResponse() {
    }

    public ToolResponse(String toolName, Object result) {
        this.toolName = toolName;
        this.result = result;
    }

    public String getToolName() {
        return toolName;
    }

    public void setToolName(String toolName) {
        this.toolName = toolName;
    }

    public Object getResult() {
        return result;
    }

    public void setResult(Object result) {
        this.result = result;
    }
}