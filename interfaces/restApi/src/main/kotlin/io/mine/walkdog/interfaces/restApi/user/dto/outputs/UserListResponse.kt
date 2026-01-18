package io.mine.walkdog.interfaces.restApi.user.dto.outputs

class UserListResponse(
    val users: List<UserResponse>,
    val page: Int,
    val size: Int,
    val totalElements: Long,
    val totalPages: Int,
    val hasNext: Boolean,
    val hasPrevious: Boolean,
)
