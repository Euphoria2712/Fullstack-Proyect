package com.example.microservice_gestionproducto.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI ProductoServiceAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Microservice Producto API")
                        .version("1.0.0")
                        .description("API Para la gestion de Producto")
                        .contact(new Contact()
                                .name("Quality Wash Team")
                                .email("support@qualityweash.com")));
    }

}
