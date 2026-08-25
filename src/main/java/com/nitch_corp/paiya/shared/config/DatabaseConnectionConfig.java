package com.nitch_corp.paiya.shared.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

@Component
@Slf4j
public class DatabaseConnectionConfig {

    private final DataSource dataSource;

    @Value("${spring.datasource.url:}")
    private String databaseUrl;

    @Value("${spring.datasource.username:}")
    private String databaseUsername;

    public DatabaseConnectionConfig(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void verifyDatabaseConnection() {
        log.info("🔍 DIAGNOSTIC - Vérification de la connexion à la base de données");
        log.info("🔍 DATABASE_URL configuré: {}", databaseUrl);
        log.info("🔍 DATABASE_USERNAME configuré: {}", databaseUsername);
        
        try {
            log.info("🔄 Test de connexion à la base de données...");
            Connection connection = dataSource.getConnection();
            log.info("✅ SUCCÈS - Connexion à la base de données établie!");
            log.info("✅ URL de connexion: {}", connection.getMetaData().getURL());
            log.info("✅ Utilisateur: {}", connection.getMetaData().getUserName());
            connection.close();
        } catch (SQLException e) {
            log.error("❌ ÉCHEC - Impossible de se connecter à la base de données: {}", e.getMessage());
            log.error("❌ Cause: {}", e.getCause() != null ? e.getCause().getMessage() : "Inconnue");
            log.error("❌ SQLState: {}", e.getSQLState());
            log.error("❌ ErrorCode: {}", e.getErrorCode());
        }
    }

    public void testConnectionWithRetry() {
        int maxRetries = 10;
        int retryDelay = 5000; // 5 secondes
        
        for (int i = 1; i <= maxRetries; i++) {
            try {
                log.info("🔄 Tentative de connexion {}/{}", i, maxRetries);
                Connection connection = dataSource.getConnection();
                log.info("✅ SUCCÈS - Connexion établie à la tentative {}", i);
                connection.close();
                return;
            } catch (SQLException e) {
                log.warn("⚠️ Tentative {} échouée: {}", i, e.getMessage());
                if (i < maxRetries) {
                    try {
                        log.info("⏳ Attente de {} ms avant la prochaine tentative...", retryDelay);
                        Thread.sleep(retryDelay);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        log.error("❌ Interruption du thread de retry");
                        return;
                    }
                } else {
                    log.error("❌ ÉCHEC FINAL - Toutes les tentatives de connexion ont échoué");
                }
            }
        }
    }
}
