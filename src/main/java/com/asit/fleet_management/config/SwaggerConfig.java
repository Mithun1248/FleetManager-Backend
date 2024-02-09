package com.asit.fleet_management.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Configuration;

@Configuration
@SecurityScheme(name = "JwtSecurity",scheme="bearer",
        type= SecuritySchemeType.HTTP,bearerFormat = "JWT")
@OpenAPIDefinition(info = @Info(title = "Fleet Management", version = "1.0"))
public class SwaggerConfig {

}
