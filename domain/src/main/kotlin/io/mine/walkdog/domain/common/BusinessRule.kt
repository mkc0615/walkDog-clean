package io.mine.walkdog.domain.common

interface BusinessRule {
    fun isBroken(): Boolean
    fun message(): String
}

class BusinessRuleViolationException(message: String) : RuntimeException(message)

fun checkRule(rule: BusinessRule) {
    if (rule.isBroken()) {
        throw BusinessRuleViolationException(rule.message())
    }
}
