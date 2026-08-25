package com.nitch_corp.paiya.shared.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.Components;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@Configuration
public class OpenAPIConfiguration {

    private static final Logger logger = LoggerFactory.getLogger(OpenAPIConfiguration.class);

    @Value("${server.port:8080}")
    private int serverPort;

    @Value("${spring.profiles.active:dev}")
    private String activeProfile;
    
    @Value("${server.url:}")
    private String serverUrl;

    @Bean
    @Primary
    public OpenAPI customOpenAPI() {
        // Debug logging pour diagnostiquer l'injection SERVER_URL
        logger.info("🔧 OpenAPI Configuration - Profil actif: {}", activeProfile);
        logger.info("🔧 OpenAPI Configuration - Port serveur: {}", serverPort);
        logger.info("🔧 OpenAPI Configuration - SERVER_URL injecté: '{}'", serverUrl);
        logger.info("🔧 OpenAPI Configuration - SERVER_URL vide? {}", (serverUrl == null || serverUrl.trim().isEmpty()));
        
        // Configuration du contact
        Contact contact = new Contact()
                .name("NITCH Corp")
                .email("dev@nitchcorp.com")
                .url("https://nitchcorp.com");

        // Configuration de la licence
        License license = new License()
                .name("MIT License")
                .url("https://opensource.org/licenses/MIT");

        Info info = new Info()
                .title("Titan Backend API")
                .version("1.0.0")
                .contact(contact)
                .license(license)
                .description("API REST pour l'application Titan - Plateforme complète incluant la livraison, événements, restauration, immobilier et gestion de contenu. Développé avec Spring Boot 3 et Spring Modulith.");

        // Configuration des serveurs selon le profil actif
        List<Server> servers;
        if ("prod".equals(activeProfile)) {
            // En production, utiliser l'URL du VPS
            String vpsUrl = "http://161.97.110.189:8082";
            
            // Si SERVER_URL est défini et non vide, l'utiliser, sinon utiliser l'URL VPS
            String finalUrl = (serverUrl != null && !serverUrl.trim().isEmpty()) ? 
                serverUrl : vpsUrl;
            
            logger.info("🚀 PRODUCTION - URL VPS: {}", vpsUrl);
            logger.info("🚀 PRODUCTION - URL finale sélectionnée: {}", finalUrl);
            logger.info("🚀 PRODUCTION - Source URL: {}", 
                (serverUrl != null && !serverUrl.trim().isEmpty()) ? "SERVER_URL (injecté)" : "URL VPS");
            
            Server prodServer = new Server()
                    .url(finalUrl)
                    .description("Serveur de production VPS - " + activeProfile + " (URL: " + finalUrl + ")");
            servers = List.of(prodServer);
        } else {
            // En développement, serveur local + production
            Server devServer = new Server()
                    .url("http://localhost:" + serverPort)
                    .description("Serveur de développement - " + activeProfile);
            
            String renderUrl = "https://titan-backend-springboot-new-oa6a.onrender.com";
            String finalUrl = (serverUrl != null && !serverUrl.trim().isEmpty()) ? 
                serverUrl : renderUrl;
            
            logger.info("🛠️ DÉVELOPPEMENT - URL locale: http://localhost:{}", serverPort);
            logger.info("🛠️ DÉVELOPPEMENT - URL Render: {}", finalUrl);
            
            Server prodServer = new Server()
                    .url(finalUrl)
                    .description("Serveur de production - " + activeProfile);
            servers = List.of(devServer, prodServer);
        }

        return new OpenAPI()
                .info(info)
                .servers(servers)
                .components(new Components()
                        .addSecuritySchemes("bearerAuth", new SecurityScheme()
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")
                                .description("JWT token pour l'authentification")))
                .addSecurityItem(new SecurityRequirement().addList("bearerAuth"));
    }
}
