package com.awd.trustservice.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI trustServiceOpenAPI() {
        return new OpenAPI().info(new Info()
                .title("ZeroGaspi TN - trust-service")
                .description("Avis, signalements, score de confiance, moderation et charte d'hygiene")
                .version("v1"));
    }
}
