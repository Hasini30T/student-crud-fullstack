package com.example.studentcrud.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI studentOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Student CRUD API")
                        .description("Swagger documentation for Student CRUD endpoints.")
                        .version("1.0.0"));
    }
}
