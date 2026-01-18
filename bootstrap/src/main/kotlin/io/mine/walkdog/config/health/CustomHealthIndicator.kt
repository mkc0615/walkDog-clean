package io.mine.walkdog.config.health

import org.springframework.boot.actuate.health.Health
import org.springframework.boot.actuate.health.HealthIndicator
import org.springframework.stereotype.Component

@Component
class CustomHealthIndicator : HealthIndicator {
    override fun health(): Health {
        return try {

            // custom health checks here

            Health.up()
                .withDetail("app", "WalkDog")
                .withDetail("version", "1.0.0")
                .withDetail("status", "healthy")
                .build()
        } catch (e: Exception) {
            Health.down()
                .withDetail("error", e.message)
                .build()
        }
    }
}
