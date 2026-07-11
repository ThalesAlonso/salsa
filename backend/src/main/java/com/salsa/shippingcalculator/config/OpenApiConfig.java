package com.salsa.shippingcalculator.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

	@Bean
	OpenAPI shippingCalculatorOpenApi() {
		return new OpenAPI()
				.info(new Info()
						.title("Shipping Calculator API")
						.description("API for calculating shipping prices by distance, weight, and shipping type.")
						.version("v1"));
	}
}
