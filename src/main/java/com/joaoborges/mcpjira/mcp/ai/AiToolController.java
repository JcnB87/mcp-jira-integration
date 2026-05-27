package com.joaoborges.mcpjira.mcp.ai;

import com.joaoborges.mcpjira.mcp.tool.ToolResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/mcp/ai")
public class AiToolController {

    private final AiToolService aiToolService;

    public AiToolController(AiToolService aiToolService) {
        this.aiToolService = aiToolService;
    }

    @PostMapping("/execute")
    public ToolResponse execute(@RequestBody PromptRequest request) {
        return aiToolService.executeFromPrompt(request.prompt());
    }

    public record PromptRequest(String prompt) {
    }
}