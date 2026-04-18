package com.example.Student.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI StudentManagementOpenAPI(){
        return new OpenAPI()
                .info(new Info()
                        .title("Student Management API")
                        .description("REST APIs FOR STUDENT MANAGEMENT")
                        .version("1.0.0")
                        .contact( new Contact()
                                .name("Salton Joe")
                                .email("salton@gmail.com")
                        )
                );
    }
}
