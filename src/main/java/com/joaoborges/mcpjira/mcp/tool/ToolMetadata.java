package com.joaoborges.mcpjira.mcp.tool;

import java.util.Map;

public class ToolMetadata {

    private String name;
    private String description;
    private Map<String, String> inputSchema;

    public ToolMetadata(String name,
            String description,
            Map<String, String> inputSchema) {

        this.name = name;
        this.description = description;
        this.inputSchema = inputSchema;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Map<String, String> getInputSchema() {
        return inputSchema;
    }
}