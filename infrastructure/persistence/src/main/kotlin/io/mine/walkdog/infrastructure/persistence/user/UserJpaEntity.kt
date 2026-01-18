package io.mine.walkdog.infrastructure.persistence.user

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.Instant

@Entity
@Table(name = "users")
data class UserJpaEntity(
    @Id
    @Column(name = "id", nullable = false, length = 36)
    val id: String,

    @Column(name = "email", nullable = false, unique = true, length = 255)
    val email: String,

    @Column(name = "username", nullable = false, length = 50)
    val username: String,

    @Column(name = "password", nullable = false, length = 50)
    val password: String,

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 30)
    val status: UserStatusEntity,

    @Column(name = "created_at", nullable = false)
    val createdAt: Instant,

    @Column(name = "updated_at", nullable = false)
    val updatedAt: Instant,
) {
    constructor() : this(
        id = "",
        email = "",
        username = "",
        password = "",
        status = UserStatusEntity.ACTIVE,
        createdAt = Instant.now(),
        updatedAt = Instant.now(),
    )
}

enum class UserStatusEntity {
    ACTIVE,
    INACTIVE
}
