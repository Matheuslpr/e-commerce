package dev.matheus.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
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
                        .title("E-commerce API")
                        .description(
                                """
                                API para gerenciamento de e-commerce, incluindo:
                                
                                - Autenticação e controle de acesso com JWT (roles USER e ADMIN)
                                - Cadastro e gerenciamento de produtos
                                - Criação de pedidos com validação e baixa automática de estoque
                                - Movimentações manuais de estoque (entradas e saídas)
                                - Consulta administrativa de usuários
                                
                                Projeto desenvolvido com Spring Boot para fins educacionais.
                                """
                        )
                        .version("v1.0.0")
                        .contact(new Contact()
                                .name("Matheus Luiz Pereira Rodrigues")
                                .email("rmatheusluiz@gmail.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0"))
                )
                .servers(List.of(new Server()
                        .url("http://localhost:8080")
                        .description("Servidor Local")))
                .externalDocs(new ExternalDocumentation()
                        .description("Repositório do Projeto")
                        .url("https://github.com/Matheuslpr/e-commerce"))
                .components(new Components()
                        .addSecuritySchemes("bearerAuth", new SecurityScheme()
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")))
                .addSecurityItem(new SecurityRequirement().addList("bearerAuth"));
    }
}
