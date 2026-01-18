package io.mine.walkdog.infrastructure.persistence.user

import io.mine.walkdog.application.user.port.UserRepository
import io.mine.walkdog.domain.user.User
import io.mine.walkdog.domain.user.UserId
import org.springframework.data.domain.PageRequest
import org.springframework.data.domain.Sort
import org.springframework.stereotype.Repository
import org.springframework.transaction.annotation.Transactional

@Repository
@Transactional
class UserRepositoryAdapter(
    private val mapper: UserEntityMapper,
    private val jpaRepository: UserJpaRepository
) : UserRepository {
    override fun save(user: User): User {
        val entity = mapper.toEntity(user)
        val saved = jpaRepository.save(entity)
        return mapper.toDomain(saved)
    }

    @Transactional(readOnly = true)
    override fun findById(id: UserId): User? {
        return jpaRepository.findById(id.value)
            .map { mapper.toDomain(it) }
            .orElse(null)
    }

    @Transactional(readOnly = true)
    override fun findByEmail(email: String): User? {
        return jpaRepository.findByEmail(email)
            ?.let { mapper.toDomain(it) }
    }

    @Transactional(readOnly = true)
    override fun existsByEmail(email: String): Boolean {
        return jpaRepository.existsByEmail(email)
    }

    @Transactional(readOnly = true)
    override fun existsById(id: UserId): Boolean {
        return jpaRepository.existsById(id.value)
    }

    override fun deleteById(id: UserId) {
        jpaRepository.deleteById(id.value)
    }

    @Transactional(readOnly = true)
    override fun findByNameContaining(
        searchTerm: String,
        page: Int,
        size: Int
    ): List<User> {
        val pageable = PageRequest.of(
            page,
            size,
            Sort.by(Sort.Direction.DESC, "username")
        )

        return jpaRepository.findByNameContaining(searchTerm, pageable)
            .map { mapper.toDomain(it) }
    }

    @Transactional(readOnly = true)
    override fun countByNameContaining(searchTerm: String): Long {
        return jpaRepository.countByNameContaining(searchTerm)
    }
}
