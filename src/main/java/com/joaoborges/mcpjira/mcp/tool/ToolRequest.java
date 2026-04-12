package com.joaoborges.mcpjira.mcp.tool;

import java.util.Map;

public record ToolRequest(
        String toolName,
        Map<String, Object> arguments
) {
}