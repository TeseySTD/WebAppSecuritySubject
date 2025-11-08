package edu.skoreiko.simplewebapp.config;

/**
 * @author Rout
 * @version 1.0.0
 * @project SimpleWebApp
 * @class AuditorAwareImpl
 * @since 08.11.2025 - 14.37
 */

import org.springframework.data.domain.AuditorAware;

import java.util.Optional;

public class AuditorAwareImpl implements AuditorAware<String> {
    @Override
    public Optional<String> getCurrentAuditor() {
        return Optional.of(System.getProperty("user.name"));
    }
}
