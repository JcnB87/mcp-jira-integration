package com.joaoborges.mcpjira.mcp.tool;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/mcp")
public class McpToolController {

    private final ToolRegistry toolRegistry;

    public McpToolController(ToolRegistry toolRegistry) {
        this.toolRegistry = toolRegistry;
    }

    @GetMapping("/tools")
    public List<ToolMetadata> listTools() {
        return toolRegistry.listToolMetadata();
    }

    @PostMapping("/execute")
    public ToolResponse execute(@RequestBody ToolRequest request) {
        return toolRegistry.execute(request);
    }
}