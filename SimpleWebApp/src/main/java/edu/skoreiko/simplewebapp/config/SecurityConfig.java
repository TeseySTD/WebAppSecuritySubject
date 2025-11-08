package edu.skoreiko.simplewebapp.config;

/**
 * @author Rout
 * @version 1.0.0
 * @project SimpleWebApp
 * @class SecurityConfig
 * @since 07.11.2025 - 20.39
 */

import org.springframework.aop.Advisor;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Role;
import org.springframework.http.HttpMethod;
import org.springframework.security.authorization.method.AuthorizationManagerBeforeMethodInterceptor;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean
    @Role(BeanDefinition.ROLE_INFRASTRUCTURE)
    public static Advisor preAuthorizeMethodInterceptor() {
        return AuthorizationManagerBeforeMethodInterceptor.preAuthorize();
    }


    @Bean
    public static PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    // Security filter chain
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth
                        // public page
                        .requestMatchers("/index.html").permitAll()

//                        // library greetings
//                        .requestMatchers("/api/v1/books/lib/unknown").permitAll()
//                        .requestMatchers("/api/v1/books/lib/user").hasRole("USER")
//                        .requestMatchers("/api/v1/books/lib/admin").hasRole("ADMIN")
//                        .requestMatchers("/api/v1/books/lib/superadmin").hasRole("SUPERADMIN")
//
//                        // CRUD on books
//                        .requestMatchers(HttpMethod.GET, "/api/v1/books").hasAnyRole("USER","ADMIN","SUPERADMIN")     // GET all
//                        .requestMatchers(HttpMethod.GET, "/api/v1/books/*").hasAnyRole("USER","ADMIN","SUPERADMIN") // GET one (by id)
//
//                        .requestMatchers(HttpMethod.POST, "/api/v1/books").hasRole("ADMIN")   // create
//                        .requestMatchers(HttpMethod.PUT, "/api/v1/books").hasRole("ADMIN")    // update
//
//                        .requestMatchers(HttpMethod.DELETE, "/api/v1/books/*").hasRole("SUPERADMIN") // delete by id
//
                        // any other request must be authenticated
//                        .anyRequest().authenticated()
                        .anyRequest().permitAll()
                )
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {

        UserDetails admin = User.builder()
                .username("admin")
                .password(passwordEncoder().encode("admin"))
                .roles("ADMIN")
                .build();

        UserDetails user = User.builder()
                .username("user")
                .password(passwordEncoder().encode("user"))
                .roles("USER")
                .build();

        UserDetails superadmin = User.builder()
                .username("superadmin")
                .password(passwordEncoder().encode("superadmin"))
                .roles("SUPERADMIN")
                .build();

        return new InMemoryUserDetailsManager(admin, user, superadmin);
    }
}
