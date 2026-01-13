package serratec.info4.redes_socias.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.models.Components;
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
@OpenAPIDefinition(
        servers = {
               @io.swagger.v3.oas.annotations.servers.Server(url = "http://35.238.72.79:8005", description = "Servidor Produção"),
               @io.swagger.v3.oas.annotations.servers.Server(url = "http://localhost:8080", description = "Servidor Local")
        }
)
public class SwaggerConfig {

    @Bean
    public OpenAPI myOpenApi() {
        Server devServer = new Server();

        devServer.setUrl("http://localhost:8080");
        devServer.setDescription("Servidor local!");

        Contact contact = new Contact();
        // Preencha se quiser: contact.setEmail("seu@email.com");

        License apacheLicense = new License().name("Apache license Version 2.0")
                .url("https://www.apache.org/licenses/LICENSE-2.0");

        Info info = new Info()
                .title("API - Serratec Info4")
                .version("1.0")
                .contact(contact)
                .description("API do projeto aplicado Serratec-Info4")
                .termsOfService("https://www.serratec.org.br/")
                .license(apacheLicense);

        // --- CONFIGURAÇÃO DO JWT AQUI ---
        SecurityScheme securityScheme = new SecurityScheme()
                .type(SecurityScheme.Type.HTTP)
                .scheme("bearer")
                .bearerFormat("JWT")
                .name("Authorization");

        return new OpenAPI()
                .info(info)
                .servers(List.of(devServer))
                // Adiciona o requerimento de segurança globalmente
                .addSecurityItem(new SecurityRequirement().addList("bearerAuth"))
                // Define o componente de segurança
                .components(new Components().addSecuritySchemes("bearerAuth", securityScheme));
    }
}