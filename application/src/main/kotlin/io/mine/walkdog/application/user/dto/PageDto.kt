package io.mine.walkdog.application.user.dto

data class PageDto<T>(
    val content: List<T>,
    val page: Int,
    val size: Int,
    val totalElements: Long,
    val totalPages: Int,
) {
    val hasNext: Boolean = (page < totalPages -1)
    val hasPrevious: Boolean = (page > 0)
}
