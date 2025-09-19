package com.hotel.backend.Shared.Config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI hotelManagementApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("API – Hotel Management System")
                        .description(
                                "Interactive documentation of the Hotel Management System endpoints, including Reservations, Housekeeping, and Billing modules.")
                        .version("1.0.0"));
    }
}
