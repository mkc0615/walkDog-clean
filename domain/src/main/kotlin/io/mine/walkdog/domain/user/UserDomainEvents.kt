package io.mine.walkdog.domain.user

import io.mine.walkdog.domain.common.BaseDomainEvent

data class UserCreateEvent (
    val userId: String,
    val username : String,
    val email: String,
) : BaseDomainEvent()

data class UserActivatedEvent(
    val userId: String,
) : BaseDomainEvent()

data class UserDeactivatedEvent(
    val userId: String,
) : BaseDomainEvent()

data class UserProfileUpdatedEvent(
    val userId: String,
    val updatedFields: Map<String, Any>
) : BaseDomainEvent()

data class UserEmailUpdatedEvent(
    val userId: String,
    val oldEmail: String,
    val newEmail: String
) : BaseDomainEvent()
