package com.joaoborges.mcpjira.domain.model;

// Classe de domínio que representa uma issue do Jira, contendo chave, resumo e status.
public class JiraIssue {

    private final String key;
    private final String summary;
    private final String status;

    public JiraIssue(String key, String summary, String status) {
        this.key = key;
        this.summary = summary;
        this.status = status;
    }

    public String getKey() {
        return key;
    }

    public String getSummary() {
        return summary;
    }

    public String getStatus() {
        return status;
    }
}