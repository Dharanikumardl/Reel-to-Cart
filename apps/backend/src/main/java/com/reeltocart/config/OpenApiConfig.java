package com.reeltocart.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI reelToCartOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("AI Reel-to-Cart Widget API")
                        .description("Backend APIs for video import, AI tagging, feed delivery, and Shopify integration.")
                        .version("v1"))
                .externalDocs(new ExternalDocumentation()
                        .description("Project docs")
                        .url("https://example.com/docs"));
    }
}
