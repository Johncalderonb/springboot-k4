package com.k4.proyecto_k4;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@SpringBootApplication
public class ProyectoK4Application {

	public static void main(String[] args) {
		SpringApplication.run(ProyectoK4Application.class, args);
		System.out.println("Here!");
	}

	//Configuracion de CORS a nivel de Spring MVC: permite que otros origenes consuman la API
	@Configuration
	public static class MyConfiguration{
		@Bean
		public WebMvcConfigurer corsConfigurer(){
			return new WebMvcConfigurer() {
				@Override
				public void addCorsMappings(CorsRegistry registry) {
					registry.addMapping("/**")
							.allowedMethods("HEAD", "GET", "POST", "PUT", "DELETE", "PATCH");
				}
			};
		}
	}
}
