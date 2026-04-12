package com.joaoborges.mcpjira.infrastructure.jira;

import com.joaoborges.mcpjira.domain.model.JiraIssue;
import com.joaoborges.mcpjira.domain.port.JiraGateway;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
@SuppressWarnings("unchecked")
// Implementação da interface JiraGateway que realiza operações no Jira via REST API.
public class JiraRestGateway implements JiraGateway {

    private final JiraClient jiraClient;

    public JiraRestGateway(JiraClient jiraClient) {
        this.jiraClient = jiraClient;
    }

    @Override
    public List<JiraIssue> listIssues(String projectKey) {
        Map<String, Object> response = jiraClient.restClient()
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path("/rest/api/3/search/jql")
                        .queryParam("jql", "project=" + projectKey)
                        .queryParam("fields", "summary,status")
                        .build())
                .retrieve()
                .body(Map.class);

        List<JiraIssue> result = new ArrayList<>();

        if (response == null) {
            return result;
        }

        List<Map<String, Object>> issues = (List<Map<String, Object>>) response.get("issues");
        if (issues == null) {
            return result;
        }

        for (Map<String, Object> issue : issues) {
            String key = (String) issue.get("key");

            Map<String, Object> fields = (Map<String, Object>) issue.get("fields");
            String summary = fields != null ? (String) fields.get("summary") : null;

            String status = "Unknown";
            if (fields != null) {
                Map<String, Object> statusMap = (Map<String, Object>) fields.get("status");
                if (statusMap != null) {
                    status = (String) statusMap.get("name");
                }
            }

            result.add(new JiraIssue(key, summary, status));
        }

        return result;
    }


    @Override
    public String createIssue(String projectKey, String summary, String description) {

        Map<String, Object> body = Map.of(
                "fields", Map.of(
                        "project", Map.of("key", projectKey),
                        "summary", summary,
                        "description", Map.of(
                                "type", "doc",
                                "version", 1,
                                "content", List.of(
                                        Map.of(
                                                "type", "paragraph",
                                                "content", List.of(
                                                        Map.of(
                                                                "type", "text",
                                                                "text", description
                                                        )
                                                )
                                        )
                                )
                        ),
                        "issuetype", Map.of("name", "Task")
                )
        );

        Map<String, Object> response = jiraClient.restClient()
                .post()
                .uri("/rest/api/3/issue")
                .body(body)
                .retrieve()
                .body(Map.class);

        return (String) response.get("key");
    }
}