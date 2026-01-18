package io.mine.walkdog.application.user.port

import io.mine.walkdog.domain.user.User
import io.mine.walkdog.domain.user.UserId
import java.util.*

interface UserRepository {
    fun save(user: User): User
    fun findById(id: UserId): User?
    fun findByEmail(email: String): User?
    fun existsByEmail(email: String): Boolean
    fun existsById(id: UserId): Boolean
    fun deleteById(id: UserId)
    fun findByNameContaining(searchTerm: String, page: Int, size: Int): List<User>
    fun countByNameContaining(searchTerm: String): Long
}
