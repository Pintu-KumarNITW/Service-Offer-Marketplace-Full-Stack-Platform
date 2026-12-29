package app.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.security.*;

@OpenAPIDefinition(security = @SecurityRequirement(name = "bearer"))
@SecurityScheme(
  name = "bearer",
  type = SecuritySchemeType.HTTP,
  scheme = "bearer",
  bearerFormat = "JWT"
)
@org.springframework.context.annotation.Configuration
class OpenApiConfig {}
