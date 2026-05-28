package com.joaoborges.mcpjira.mcp.tool;

public interface Tool {

    String name();

    ToolMetadata metadata();

    ToolResponse execute(ToolRequest request);
}