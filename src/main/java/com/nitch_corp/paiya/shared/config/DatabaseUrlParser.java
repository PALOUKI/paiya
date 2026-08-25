package com.nitch_corp.paiya.shared.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationStartingEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.net.URISyntaxException;

@Component
@Slf4j
public class DatabaseUrlParser implements ApplicationListener<ApplicationStartingEvent> {

    @Override
    public void onApplicationEvent(ApplicationStartingEvent event) {
        String databaseUrl = System.getenv("DATABASE_URL");
        if (databaseUrl != null && databaseUrl.contains("@")) {
            log.info("🔧 PARSING DATABASE_URL from Render format...");
            try {
                parseDatabaseUrl(databaseUrl);
            } catch (Exception e) {
                log.error("❌ Erreur lors du parsing de DATABASE_URL: {}", e.getMessage());
            }
        }
    }

    private void parseDatabaseUrl(String databaseUrl) throws URISyntaxException {
        // Format Render: postgresql://username:password@host:port/database
        // Convertir vers format Spring Boot séparé
        
        URI uri = new URI(databaseUrl.replace("postgresql://", "http://"));
        
        String host = uri.getHost();
        int port = uri.getPort() != -1 ? uri.getPort() : 5432;
        String database = uri.getPath().substring(1); // Enlever le '/' initial
        String userInfo = uri.getUserInfo();
        
        if (userInfo != null && userInfo.contains(":")) {
            String[] credentials = userInfo.split(":");
            String username = credentials[0];
            String password = credentials[1];
            
            // Construire l'URL JDBC propre
            String jdbcUrl = String.format("jdbc:postgresql://%s:%d/%s?sslmode=require", host, port, database);
            
            // Définir les variables système pour Spring Boot
            System.setProperty("spring.datasource.url", jdbcUrl);
            System.setProperty("spring.datasource.username", username);
            System.setProperty("spring.datasource.password", password);
            
            log.info("✅ DATABASE_URL parsé avec succès:");
            log.info("   Host: {}", host);
            log.info("   Port: {}", port);
            log.info("   Database: {}", database);
            log.info("   Username: {}", username);
            log.info("   JDBC URL: {}", jdbcUrl);
        }
    }
}
