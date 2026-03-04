package org.faktorips.tutorial.productdata;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(
	info = @Info(
		title = "HausratProductsApp",
		version = "1.0",
		description = "API documentation"
	)
)
public class FaktorIPSApp {

	public static void main(String[] args) {
		SpringApplication.run(
			FaktorIPSApp.class,
			args
		);
	}

}