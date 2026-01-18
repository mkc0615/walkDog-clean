package io.mine.walkdog.config

import io.swagger.v3.oas.models.OpenAPI
import io.swagger.v3.oas.models.info.Contact
import io.swagger.v3.oas.models.info.Info
import io.swagger.v3.oas.models.info.License
import io.swagger.v3.oas.models.servers.Server
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class OpenApiConfiguration {
    @Value("\${app.version:1.0.0}")
    private lateinit var appVersion: String

    @Value("\${server.port:8080}")
    private lateinit var serverPort: String

    @Bean
    fun openAPI(): OpenAPI {
        return OpenAPI()
            .info(
                Info()
                    .title("WalkDog API")
                    .description("REST API for WalkDog - Dog Walking Service Platform")
                    .version(appVersion)
                    .contact(
                        Contact()
                            .name("WalkDog Development Team")
                            .email("dev@walkdog.io")
                            .url("https://walkdog.io")
                    )
                    .license(
                        License()
                            .name("MIT License")
                            .url("https://opensource.org/licenses/MIT")
                    )
            )
            .servers(
                listOf(
                    Server()
                        .url("http://localhost:$serverPort")
                        .description("Local Development Server"),
                    Server()
                        .url("https://api.walkdog.io")
                        .description("Production Server")
                )
            )
    }
}