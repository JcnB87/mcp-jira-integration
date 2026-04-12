package com.joaoborges.mcpjira.infrastructure.jira;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import com.joaoborges.mcpjira.config.JiraProperties;

// Cliente responsável por configurar e fornecer o RestClient autenticado para comunicação com a API do Jira.
@Component
public class JiraClient {

    private final RestClient restClient;

    public JiraClient(JiraProperties properties) {
        String auth = properties.getEmail() + ":" + properties.getToken();
        String encodedAuth = Base64.getEncoder()
                .encodeToString(auth.getBytes(StandardCharsets.UTF_8));

        this.restClient = RestClient.builder()
                .baseUrl(properties.getBaseUrl())
                .defaultHeader(HttpHeaders.AUTHORIZATION, "Basic " + encodedAuth)
                .defaultHeader(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
                .build();
    }

    public RestClient restClient() {
        return restClient;
    }
}
