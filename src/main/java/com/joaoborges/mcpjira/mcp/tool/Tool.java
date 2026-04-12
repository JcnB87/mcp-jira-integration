package com.joaoborges.mcpjira.mcp.tool;

public interface Tool {
    String name();
    ToolResponse execute(ToolRequest request);
}