package io.mine.walkdog.domain.user

import io.mine.walkdog.domain.common.ValueObject
import java.util.UUID

@JvmInline
value class UserId(val value: String) : ValueObject {
    companion object {
        fun generate() : UserId {
            return UserId(java.util.UUID.randomUUID().toString())
        }

        fun of(value: String): UserId {
            return UserId(value)
        }

        private fun isValidUUID(value: String): Boolean {
            return try {
                UUID.fromString(value)
                true
            } catch (ex: IllegalArgumentException){
                false
            }
        }
    }

    override fun toString(): String = value
}
