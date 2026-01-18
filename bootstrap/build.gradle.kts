plugins {
    kotlin("jvm")
    kotlin("plugin.spring")
    kotlin("plugin.jpa")
    id("org.springframework.boot")
    id("io.spring.dependency-management")
}

dependencies {
    // ===================================================================
    // Internal Modules
    // ===================================================================
    implementation(project(":domain"))
    implementation(project(":application"))
    implementation(project(":infrastructure:persistence"))
    implementation(project(":infrastructure:messaging"))
    implementation(project(":interfaces:restApi"))

    // ===================================================================
    // Spring Boot Starters
    // ===================================================================
    implementation("org.springframework.boot:spring-boot-starter")
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("org.springframework.boot:spring-boot-starter-validation")
    implementation("org.springframework.boot:spring-boot-starter-actuator")
    implementation("org.springframework.boot:spring-boot-starter-security")

    // ===================================================================
    // Kafka
    // ===================================================================
    implementation("org.springframework.kafka:spring-kafka")

    // ===================================================================
    // Database
    // ===================================================================
    runtimeOnly("org.postgresql:postgresql")

    // ===================================================================
    // Monitoring & Metrics
    // ===================================================================
    implementation("io.micrometer:micrometer-registry-prometheus")

    // ===================================================================
    // OpenAPI/Swagger
    // ===================================================================
    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:2.2.0")

    // ===================================================================
    // Kotlin
    // ===================================================================
    implementation("org.jetbrains.kotlin:kotlin-stdlib")
    implementation("org.jetbrains.kotlin:kotlin-reflect")
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin")
    implementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310")

    // ===================================================================
    // Logging
    // ===================================================================
    implementation("io.github.microutils:kotlin-logging-jvm:3.0.5")

    // ===================================================================
    // Testing
    // ===================================================================
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("org.springframework.kafka:spring-kafka-test")
    testImplementation("org.springframework.security:spring-security-test")
    testImplementation("io.mockk:mockk:1.13.8")
    testImplementation("com.h2database:h2")
}

// ===================================================================
// Build Configuration
// ===================================================================

tasks.withType<org.springframework.boot.gradle.tasks.bundling.BootJar> {
    enabled = true
    archiveFileName.set("walkdog-${version}.jar")

    // Layered JAR for Docker optimization
    layered {
        enabled = true
    }
}

tasks.withType<Jar> {
    enabled = false
}

tasks.test {
    useJUnitPlatform()
}
