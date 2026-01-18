package io.mine.walkdog.domain.user

import io.mine.walkdog.domain.common.BusinessRuleViolationException

sealed class UserDomainException(message: String): RuntimeException(message)

class UserNotFoundException(userId: String): UserDomainException("User Not Found : $userId")

class UserValidationException(message: String): UserDomainException(message)
