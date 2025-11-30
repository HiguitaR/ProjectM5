package com.higuitar.projectm5.config;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    OpenAPI openApi(){
        return new OpenAPI()
                .info(new Info()
                        .title("Book management API")
                        .description("Book management for virtual library system")
                        .version("v1.0")
                        .license(new License()
                                .name("MIT licence")
                                .url("https://opensource.org/licence/MIT"))
                        .contact(new Contact()
                                .name("Dev Juan")
                                .email("devjuan06@gmail.com")
                                .url("https://github.com/HiguitaR")

                        )
                )
                .servers(List.of(
                        new Server().url("localhost:8080/api/books")
                                .description("Development environment"),
                        new Server().url("https://academic.edu/opensorce")
                                .description("Production environment")
                ));
    }
}
