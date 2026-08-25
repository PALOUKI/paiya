package com.nitch_corp.paiya.shared.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

/**
 * Composant de débogage pour diagnostiquer l'injection des variables d'environnement sur Render
 */
@Component
public class EnvironmentDebugger implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(EnvironmentDebugger.class);

    @Autowired
    private Environment environment;

    @Override
    public void run(String... args) throws Exception {
        // Vérifier si le débogage des variables d'environnement est activé
        String debugEnvVars = environment.getProperty("DEBUG_ENV_VARS", "false");
        
        if ("true".equalsIgnoreCase(debugEnvVars)) {
            logger.info("=== DÉBOGAGE VARIABLES D'ENVIRONNEMENT RENDER ===");
            
            // Variables de base de données
            logEnvironmentVariable("DATABASE_URL");
            logEnvironmentVariable("DATABASE_USERNAME");
            logEnvironmentVariable("DATABASE_PASSWORD");
            logEnvironmentVariable("DATABASE_HOST");
            logEnvironmentVariable("DATABASE_PORT");
            logEnvironmentVariable("DATABASE_NAME");
            
            // Variables MinIO
            logEnvironmentVariable("MINIO_URL");
            logEnvironmentVariable("MINIO_ACCESS_KEY");
            logEnvironmentVariable("MINIO_SECRET_KEY");
            
            // Variables JWT
            logEnvironmentVariable("JWT_SECRET");
            logEnvironmentVariable("JWT_EXPIRATION_MS");
            
            // Variables serveur
            logEnvironmentVariable("SERVER_URL");
            logEnvironmentVariable("SERVER_PORT");
            logEnvironmentVariable("SPRING_PROFILES_ACTIVE");
            
            // Configuration Spring DataSource résolue
            logger.info("=== CONFIGURATION SPRING DATASOURCE RÉSOLUE ===");
            logResolvedProperty("spring.datasource.url");
            logResolvedProperty("spring.datasource.username");
            logResolvedProperty("spring.datasource.password");
            
            logger.info("=== FIN DÉBOGAGE VARIABLES D'ENVIRONNEMENT ===");
        }
    }
    
    private void logEnvironmentVariable(String key) {
        String value = System.getenv(key);
        if (value != null) {
            // Masquer les mots de passe et secrets
            if (key.toLowerCase().contains("password") || key.toLowerCase().contains("secret")) {
                logger.info("ENV[{}] = [MASQUÉ - {} caractères]", key, value.length());
            } else {
                logger.info("ENV[{}] = {}", key, value);
            }
        } else {
            logger.warn("ENV[{}] = NON DÉFINIE", key);
        }
    }
    
    private void logResolvedProperty(String key) {
        String value = environment.getProperty(key);
        if (value != null) {
            // Masquer les mots de passe
            if (key.toLowerCase().contains("password")) {
                logger.info("PROP[{}] = [MASQUÉ - {} caractères]", key, value.length());
            } else {
                logger.info("PROP[{}] = {}", key, value);
            }
        } else {
            logger.warn("PROP[{}] = NON DÉFINIE", key);
        }
    }
}
