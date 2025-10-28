package com.example.APIAnalitica;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@SpringBootApplication
public class ApiAnaliticaApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApiAnaliticaApplication.class, args);
	}
	@Bean
	public WebMvcConfigurer corsConfigurer() {
		return new WebMvcConfigurer() {
			@Override
			public void addCorsMappings(CorsRegistry registry) {
				registry.addMapping("/**") // Aplica a todos los endpoints
						.allowedOriginPatterns("*") // Permite todos los orígenes
						.allowedMethods("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS") // Todos los métodos HTTP
						.allowedHeaders("*") // Todos los encabezados
						.allowCredentials(false); // Permite el envío de cookies/autenticación (si lo necesitas)
			}
		};
	}
}


