package io.mine.walkdog.infrastructure.persistence.user

import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository

@Repository
interface UserJpaRepository : JpaRepository<UserJpaEntity, String> {
    fun findByEmail(email: String): UserJpaEntity?

    fun existsByEmail(email: String): Boolean

    @Query(
        """
            SELECT u FROM UserJpaEntity u
            WHERE u.username LIKE CONCAT('%', :searchTerm, '%')
        """
    )
    fun findByNameContaining(
        @Param("searchTerm") searchTerm: String,
        pageable: Pageable
    ): List<UserJpaEntity>

    @Query(
        """
            SELECT COUNT(u) FROM UserJpaEntity u 
            WHERE u.username LIKE CONCAT('%', :searchTerm, '%')
        """
    )
    fun countByNameContaining(@Param("searchTerm") searchTerm: String): Long
}
