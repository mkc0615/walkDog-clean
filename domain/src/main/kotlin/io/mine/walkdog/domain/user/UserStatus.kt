package io.mine.walkdog.domain.user

enum class UserStatus {
    ACTIVE,
    INACTIVE
    ;

    fun canLogin() : Boolean = this == ACTIVE
    fun canActivate() : Boolean = this == INACTIVE
    fun canDeactivate() : Boolean = this == ACTIVE
}
