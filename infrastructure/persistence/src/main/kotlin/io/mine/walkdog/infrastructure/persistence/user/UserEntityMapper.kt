package io.mine.walkdog.infrastructure.persistence.user

import io.mine.walkdog.domain.user.User
import io.mine.walkdog.domain.user.UserId
import io.mine.walkdog.domain.user.UserStatus
import org.springframework.stereotype.Component

@Component
class UserEntityMapper {
    fun toDomain(entity: UserJpaEntity): User {
        return User.reconstitute(
            id = UserId.of(entity.id),
            email = entity.email,
            username = entity.username,
            password = entity.password,
            status = toDomainStatus(entity.status),
            createdAt = entity.createdAt,
            updatedAt = entity.updatedAt,
        )
    }

    fun toEntity(user: User): UserJpaEntity {
        return UserJpaEntity(
            id = user.id.value,
            email = user.email,
            username = user.username,
            password = user.password,
            status = toEntityStatus(user.status),
            createdAt = user.createdAt,
            updatedAt = user.updatedAt,
        )
    }

    private fun toDomainStatus(status: UserStatusEntity) : UserStatus {
        return when (status) {
            UserStatusEntity.ACTIVE -> UserStatus.ACTIVE
            UserStatusEntity.INACTIVE -> UserStatus.INACTIVE
        }

    }

    private fun toEntityStatus(status: UserStatus): UserStatusEntity {
        return when (status) {
            UserStatus.ACTIVE -> UserStatusEntity.ACTIVE
            UserStatus.INACTIVE -> UserStatusEntity.INACTIVE
        }
    }
}