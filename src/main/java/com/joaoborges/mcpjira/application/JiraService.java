package com.joaoborges.mcpjira.application;

import com.joaoborges.mcpjira.domain.model.JiraIssue;
import com.joaoborges.mcpjira.domain.port.JiraGateway;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JiraService {

    private final JiraGateway jiraGateway;

    public JiraService(JiraGateway jiraGateway) {
        this.jiraGateway = jiraGateway;
    }

    public List<JiraIssue> getIssues(String projectKey) {
        return jiraGateway.listIssues(projectKey);
    }

    public String createIssue(String projectKey, String summary, String description) {
        return jiraGateway.createIssue(projectKey, summary, description);
    }
}