package com.joaoborges.mcpjira;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

import com.joaoborges.mcpjira.config.JiraProperties;

// Classe principal da aplicação Spring Boot, responsável por inicializar o contexto da aplicação.
@SpringBootApplication
@EnableConfigurationProperties(JiraProperties.class)
public class McpJiraApplication {
    public static void main(String[] args) {
        SpringApplication.run(McpJiraApplication.class, args);
    }
}