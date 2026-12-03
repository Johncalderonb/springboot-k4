package com.k4.proyecto_k4.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.tags.Tag;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

//Configura el titulo, la descripcion y la version que se ven en Swagger
//http://localhost:8080/swagger-ui/index.html
@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI apiInfo() {
        return new OpenAPI()
                .info(new Info()
                        .title("API Tienda - proyecto-k4")
                        .description("API REST para gestionar productos, ventas y detalles de venta. Campuslands - Spring Boot K4.")
                        .version("v1.0")
                        .contact(new Contact().name("John Faver Calderon").url("https://github.com/Johncalderonb")))
                //Orden en que aparecen los grupos en Swagger
                .tags(List.of(
                        new Tag().name("Productos").description("Crear, consultar, actualizar, filtrar y eliminar productos"),
                        new Tag().name("Ventas").description("Crear, consultar, actualizar y eliminar ventas"),
                        new Tag().name("Detalles de venta").description("Productos vendidos en cada venta")))
                //Agrega el boton Authorize en Swagger para pegar el token JWT
                .components(new Components()
                        .addSecuritySchemes("bearerAuth", new SecurityScheme()
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")))
                .addSecurityItem(new SecurityRequirement().addList("bearerAuth"));
    }
}
