package com.pizzaku.kitchen.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI kitchenOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Kitchen Service API")
                        .description("this is for ordering")
                        .version("v1.0"));
    }
}