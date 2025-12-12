package com.example.qualitywash.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI UsuarioServiceAPI(){
        return new OpenAPI()
                .info(new Info()
                        .title("Quality Wash API")
                        .description("API para la gestión de usuarios de Quality Wash")
                        .version("v1.0.0")
                        .contact(new Contact()
                                .name("Quality Wash Team")
                                .email("support@qualitywaash.com")));
    }

}
