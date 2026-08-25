package com.nitch_corp.paiya.shared.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@Slf4j
public class ConditionalDatabaseConfig {

    @Configuration
    @ConditionalOnProperty(name = "database.enabled", havingValue = "true", matchIfMissing = true)
    @Import({DataSourceAutoConfiguration.class, HibernateJpaAutoConfiguration.class})
    public static class DatabaseEnabledConfig {
        public DatabaseEnabledConfig() {
            log.info("✅ Configuration base de données ACTIVÉE");
        }
    }

    @Configuration
    @ConditionalOnProperty(name = "database.enabled", havingValue = "false")
    public static class DatabaseDisabledConfig {
        public DatabaseDisabledConfig() {
            log.warn("⚠️ Configuration base de données DÉSACTIVÉE - Mode dégradé");
        }
    }
}
