package io.mine.walkdog.config

import org.slf4j.LoggerFactory
import org.springframework.boot.context.event.ApplicationReadyEvent
import org.springframework.context.event.EventListener
import org.springframework.core.env.Environment
import org.springframework.stereotype.Component

@Component
class ApplicationStartupListener(
    private val environment: Environment
) {
    private val logger = LoggerFactory.getLogger(javaClass)

    @EventListener(ApplicationReadyEvent::class)
    fun onApplicationReady() {
        val activeProfiles = environment.activeProfiles.joinToString(", ")
        val port = environment.getProperty("server.port", "8080")

        logger.info(""" 
            WalkDog Application Started 
            ║  Active Profiles: $activeProfiles
            ║  Server Port: $port
            ║  API Docs: http://localhost:$port/swagger-ui.html
            ║  Health Check: http://localhost:$port/actuator/health
        """.trimIndent())
    }
}
