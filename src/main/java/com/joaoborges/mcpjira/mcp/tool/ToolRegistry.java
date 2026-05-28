package com.joaoborges.mcpjira.mcp.tool;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class ToolRegistry {

    private final Map<String, Tool> tools;

    public ToolRegistry(List<Tool> toolList) {
        this.tools = toolList.stream()
                .collect(Collectors.toMap(Tool::name, tool -> tool));
    }

    public List<String> listToolNames() {
        return tools.keySet().stream().sorted().toList();
    }

    public List<ToolMetadata> listToolMetadata() {
        return tools.values()
                .stream()
                .map(Tool::metadata)
                .sorted((a, b) -> a.getName().compareTo(b.getName()))
                .toList();
    }

    public ToolResponse execute(ToolRequest request) {

        Tool tool = tools.get(request.getToolName());

        if (tool == null) {
            throw new IllegalArgumentException("Unknown tool: " + request.getToolName());
        }

        return tool.execute(request);
    }
}