package edu.skoreiko.simplewebapp.config;

/**
 * @author Rout
 * @version 1.0.0
 * @project SimpleWebApp
 * @class AuditionConfiguration
 * @since 08.11.2025 - 14.37
 */

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

@EnableMongoAuditing
@Configuration
public class AuditionConfiguration {
    @Bean
    public AuditorAware<String> auditorAware() {
        return new AuditorAwareImpl();
    }
}
