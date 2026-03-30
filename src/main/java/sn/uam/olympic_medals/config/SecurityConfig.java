package sn.uam.olympic_medals.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // Désactive CSRF pour les API REST (simplifie les tests)
            .csrf(csrf -> csrf.disable())
            
            // Autorise toutes les requêtes pour le moment
            .authorizeHttpRequests(authz -> authz
                .anyRequest().permitAll()
            )
            
            // Active les en-têtes de sécurité
            .headers(headers -> headers
                // Protège contre les attaques XSS
                .xssProtection(xss -> xss.disable())
                // Empêche le détournement de clic (clickjacking)
                .frameOptions(frame -> frame.deny())
                // Force le type de contenu
                .contentTypeOptions(contentType -> contentType.disable())
            );
        
        return http.build();
    }
}