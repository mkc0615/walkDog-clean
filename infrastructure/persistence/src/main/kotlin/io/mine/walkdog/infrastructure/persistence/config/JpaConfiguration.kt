package io.mine.walkdog.infrastructure.persistence.config

import org.springframework.context.annotation.Configuration
import org.springframework.data.jpa.repository.config.EnableJpaRepositories
import org.springframework.transaction.annotation.EnableTransactionManagement

@Configuration
@EnableJpaRepositories(basePackages = ["io.mine.walkdog.infrastructure.persistence"])
@EnableTransactionManagement
class JpaConfiguration
