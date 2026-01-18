package io.mine.walkdog.application.common

sealed class ApplicationException(message: String, casue: Throwable? = null) : RuntimeException(message, casue)

class InvalidInputException(message: String) : ApplicationException(message)

class ResourceNotFoundException(message: String) : ApplicationException(message)

class ConflictException(message: String) : ApplicationException(message)

class UnauthorizedException(message: String) : ApplicationException(message)

class DomainBusinessRuleViolationException(message: String): ApplicationException(message)
