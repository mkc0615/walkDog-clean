package io.mine.walkdog.domain.user

import io.mine.walkdog.domain.common.AggregateRoot
import io.mine.walkdog.domain.common.checkRule
import java.time.Instant

data class User(
    override val id: UserId,
    val username: String,
    val password: String,
    val email: String,
    val status: UserStatus,
    val createdAt: Instant,
    val updatedAt: Instant,
) : AggregateRoot<UserId>() {
    fun updateName(newName: String): User {

        checkRule(UserMustBeActiveRule(status))

        if(this.username == newName) {
            return this
        }

        val updatedUser = copy(
            username = newName,
            updatedAt = Instant.now()
        )

        updatedUser.addDomainEvent(
            UserProfileUpdatedEvent(
                userId = id.value,
                updatedFields = mapOf(
                    "username" to newName,
                )
            )
        )

        return updatedUser
    }

    fun updateEmail(newEmail: String): User {

        checkRule(UserMustBeActiveRule(status))

        if(this.email == newEmail) {
            return this
        }

        val updatedUser = copy(
            email = newEmail,
            updatedAt = Instant.now()
        )

        updatedUser.addDomainEvent(
            UserEmailUpdatedEvent(
                userId = id.value,
                oldEmail = email,
                newEmail = newEmail,
            )
        )

        return updatedUser
    }

    fun activate() : User {
        checkRule(UserCannotBeActiveIfAlready(status))

        val activatedUser = copy(
            status = UserStatus.ACTIVE,
            updatedAt = Instant.now()
        )

        activatedUser.addDomainEvent(UserActivatedEvent(id.value))

        return activatedUser
    }

    fun deactivate() : User {
        checkRule(UserCannotBeInactiveIfAlready(status))

        val deactivatedUser = copy(
            status = UserStatus.INACTIVE,
            updatedAt = Instant.now()
        )

        deactivatedUser.addDomainEvent(UserDeactivatedEvent(id.value))

        return deactivatedUser
    }

    fun delete() : User {
        checkRule(UserCannotBeInactiveIfAlready(status))

        return copy(
            status = UserStatus.INACTIVE,
            updatedAt = Instant.now()
        )
    }

    fun isActive() : Boolean {
        return (status == UserStatus.ACTIVE)
    }


    companion object {
        fun create(email: String, username: String, password: String): User {
            val now = Instant.now()
            val user = User(
                id = UserId.generate(),
                username = username,
                password = password,
                email = email,
                status = UserStatus.ACTIVE,
                createdAt = now,
                updatedAt = now
            )

            user.addDomainEvent(
                UserCreateEvent(
                    userId = user.id.value,
                    username = user.username,
                    email = user.email,
                )
            )

            return user
        }

        fun reconstitute(
            id: UserId,
            email: String,
            username: String,
            password: String,
            status: UserStatus,
            createdAt: Instant,
            updatedAt: Instant,
        ) : User {
            return User(
                id = id,
                email = email,
                username = username,
                password = password,
                status = status,
                createdAt = createdAt,
                updatedAt = updatedAt,
            )
        }
    }
}
