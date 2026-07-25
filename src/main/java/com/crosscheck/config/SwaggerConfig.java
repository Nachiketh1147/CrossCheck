package com.crosscheck.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.ExternalDocumentation;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {

        Server localServer = new Server();
        localServer.setUrl("http://localhost:8080");
        localServer.setDescription("Local Development Server");

        Contact contact = new Contact();
        contact.setName("CrossCheck Development Team");
        contact.setEmail("support@crosscheck.com");
        contact.setUrl("https://crosscheck.com");

        License license = new License();
        license.setName("Apache 2.0");
        license.setUrl("https://www.apache.org/licenses/LICENSE-2.0");

        Info info = new Info()
                .title("CrossCheck API")
                .version("1.0.0")
                .description("CrossCheck - AI Powered Candidate Verification & Offer Intelligence Platform")
                .contact(contact)
                .license(license);

        ExternalDocumentation docs = new ExternalDocumentation();
        docs.setDescription("CrossCheck Documentation");
        docs.setUrl("https://crosscheck.com/docs");

        // JWT Authentication
        final String securitySchemeName = "Bearer Authentication";

        return new OpenAPI()
                .info(info)
                .servers(List.of(localServer))
                .externalDocs(docs)

                .addSecurityItem(
                        new SecurityRequirement().addList(securitySchemeName)
                )

                .components(
                        new Components()
                                .addSecuritySchemes(
                                        securitySchemeName,
                                        new SecurityScheme()
                                                .name(securitySchemeName)
                                                .type(SecurityScheme.Type.HTTP)
                                                .scheme("bearer")
                                                .bearerFormat("JWT")
                                                .description("Enter JWT Bearer Token")
                                )
                );
    }
}