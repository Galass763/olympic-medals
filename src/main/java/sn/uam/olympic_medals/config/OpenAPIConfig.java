package sn.uam.olympic_medals.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;

@Configuration
public class OpenAPIConfig {
/**
     * Crée et configure le bean OpenAPI qui sera utilisé par Swagger
     * @return OpenAPI - L'objet de configuration personnalisé
     */ 
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API Suivi Médailles Olympiques")
                        .description("Application backend pour le suivi en temps réel des médailles olympiques. " +
                                    "Gestion complète des pays, athlètes, compétitions, médailles et classements.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("NGG")  
                                .email("nafigaye180@gmail.com")  
                                .url("https://github.com/Galass763"))  
                        .license(new License()
                                .name("Apache 2.0")
                                .url("http://springdoc.org")));
    }
}
