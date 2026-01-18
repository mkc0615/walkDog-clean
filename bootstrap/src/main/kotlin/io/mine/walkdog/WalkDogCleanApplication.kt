package io.mine.walkdog

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.context.properties.ConfigurationPropertiesScan
import org.springframework.boot.runApplication

@SpringBootApplication(
    scanBasePackages = [
        "io.mine.walkdog.infrastructure",
        "io.mine.walkdog.interfaces",
        "io.mine.walkdog.application",
        "io.mine.walkdog",
    ]
)
@ConfigurationPropertiesScan
class WalkDogCleanApplication

fun main(args: Array<String>) {
    runApplication<WalkDogCleanApplication>(*args)
}
