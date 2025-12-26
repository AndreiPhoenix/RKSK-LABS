package ru.andrei.schedule.config;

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
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Schedule Service API")
                        .version("1.0.0")
                        .description("""
                    Scheduler service for automated data transfer between microservices.
                    
                    **Functionality:**
                    - Automatically transfers data from Data Service to Report Service
                    - Runs on a configurable schedule (every 30 seconds by default)
                    - Provides manual transfer capabilities
                    - Health monitoring and statistics
                    
                    **Connected Services:**
                    - Data Service: http://localhost:8085
                    - Report Service: http://localhost:8086
                    """)
                        .contact(new Contact()
                                .name("Andrei")
                                .email("andrei@example.com"))
                        .license(new License()
                                .name("MIT")
                                .url("https://opensource.org/licenses/MIT")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8087")
                                .description("Local development server")
                ));
    }
}