package com.joaoborges.mcpjira.domain.port;

import java.util.List;

import com.joaoborges.mcpjira.domain.model.JiraIssue;

// Interface que define as operações de acesso ao Jira, como listagem e criação de issues.
public interface JiraGateway {
    List<JiraIssue> listIssues(String projectKey);
    String createIssue(String projectKey, String summary, String description);
}