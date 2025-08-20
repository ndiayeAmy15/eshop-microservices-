package com.shopMS.category_service.Config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.ExternalDocumentation;

@Configuration

public class SwaggerConfig {
    @Bean
    public OpenAPI eshopOpenAPI() {
        return new OpenAPI()
                .info(new Info().title("Eshop Categorie API")
                        .description("Eshop microservices categorie documentation")
                        .version("v1.0")
                        .license(new License().name("Apache 2.0")))
                .externalDocs(new ExternalDocumentation()
                        .description("Eshop Wiki Documentation")
                        .url("https://eshop.wiki.com/docs"));
    }
}
