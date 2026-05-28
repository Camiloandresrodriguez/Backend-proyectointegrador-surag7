package com.PyintSuraG7.ProyectoIntegradorSuraG7.Configuracion;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI proyectoIntegradorOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Proyecto Integrador Sura G7 API")
                        .version("v1"));
    }
}
