
package com.example.auth_service.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        final String securitySchemeName = "bearerAuth";

        return new OpenAPI()
                .info(new Info()
                        .title("Auth Service API")
                        .version("1.0")
                        .description("API documentation for the JWT Auth Service"))
                // Add the security requirement globally
                .addSecurityItem(new SecurityRequirement().addList(securitySchemeName))
                // Define the JWT Bearer token scheme
                .components(new io.swagger.v3.oas.models.Components()
                        .addSecuritySchemes(securitySchemeName, new SecurityScheme()
                                .name(securitySchemeName)
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")));
    }
}

// =====================================================================
// FILE PURPOSE: OpenApiConfig.java
// This file configures Swagger UI to include an "Authorize" button.
// It allows developers to paste their JWT token into the Swagger UI
// so they can test protected endpoints (like /api/auth/profile).
// =====================================================================