package io.mine.walkdog.domain.user

import io.mine.walkdog.domain.common.BusinessRule

class UserMustBeActiveRule(private val status: UserStatus): BusinessRule {
    override fun isBroken(): Boolean {
        return status != UserStatus.ACTIVE
    }

    override fun message(): String {
        return "User must be ACTIVE"
    }
}

class UserCannotBeActiveIfAlready(private val status: UserStatus): BusinessRule {
    override fun isBroken(): Boolean {
        return !status.canActivate()
    }
    override fun message(): String {
        return "User already ACTIVE"
    }
}

class UserCannotBeInactiveIfAlready(private val status: UserStatus): BusinessRule {
    override fun isBroken(): Boolean {
        return !status.canDeactivate()
    }
    override fun message(): String {
        return "User already INACTIVE"
    }
}


