package com.joaoborges.mcpjira.infrastructure.jira;

import com.joaoborges.mcpjira.application.JiraService;
import com.joaoborges.mcpjira.domain.model.JiraIssue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class JiraTestController {

    private final JiraService jiraService;

    public JiraTestController(JiraService jiraService) {
        this.jiraService = jiraService;
    }

    @GetMapping("/test/issues")
    public List<JiraIssue> getIssues(@RequestParam(defaultValue = "SCRUM") String projectKey) {
        return jiraService.getIssues(projectKey);
    }

    @PostMapping("/api/jira/issues")
    public String createIssue(
            @RequestParam(defaultValue = "SCRUM") String projectKey,
            @RequestBody CreateIssueRequest request
    ) {
        return jiraService.createIssue(projectKey, request.summary, request.description);
    }

}