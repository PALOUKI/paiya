package com.nitch_corp.paiya.shared.securite.config;


import com.nitch_corp.paiya.shared.securite.mailling.entity.EmailConfiguration;
import com.nitch_corp.paiya.shared.securite.mailling.repository.EmailRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.UUID;

@Configuration
public class EmailConfigInitializer {

    private final EmailRepository emailConfigurationRepository;
    private static final Logger logger = LoggerFactory.getLogger(EmailConfigInitializer.class);

    public EmailConfigInitializer(EmailRepository emailConfigurationRepository) {
        this.emailConfigurationRepository = emailConfigurationRepository;
    }

    @Bean
    public CommandLineRunner initEmailConfig() {
        return args -> {
            try {
                if (emailConfigurationRepository.count() == 0) {
                    logger.info("Initialisation de la configuration email...");
                    EmailConfiguration emailConfig = new EmailConfiguration();
                    emailConfig.setTrackingId(UUID.randomUUID());
                    emailConfig.setHost("localhost");
                    emailConfig.setPort(1025);
                    emailConfig.setUsername("mailpit");
                    emailConfig.setPassword("mailpit");
                    emailConfig.setSmtpAuth(false);
                    emailConfig.setStarttlsEnable(false);

                    emailConfigurationRepository.save(emailConfig);
                    logger.info("Configuration email initialisée avec succès pour: {}", emailConfig.getUsername());
                } else {
                    // Mise à jour du mot de passe existant
                    logger.info("Configuration email existante trouvée, mise à jour du mot de passe...");
                    EmailConfiguration existingConfig = emailConfigurationRepository.findAll().stream().findFirst().orElse(null);
                    if (existingConfig != null) {
                        existingConfig.setUsername("mailpit");
                        existingConfig.setPassword("mailpit");
                        existingConfig.setHost("localhost");
                        existingConfig.setPort(1025);
                        existingConfig.setSmtpAuth(false);
                        existingConfig.setStarttlsEnable(false);
                        emailConfigurationRepository.save(existingConfig);
                        logger.info("Configuration email mise à jour pour: {}", existingConfig.getUsername());
                    }
                }
            } catch (Exception e) {
                logger.error("Erreur lors de l'initialisation de la configuration email", e);
                throw e;
            }
        };
    }
}

