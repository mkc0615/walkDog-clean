package io.mine.walkdog.interfaces.restApi.user

import io.mine.walkdog.application.user.usecase.*
import io.mine.walkdog.interfaces.restApi.common.ApiResponse
import io.mine.walkdog.interfaces.restApi.user.dto.inputs.CreateUserRequest
import io.mine.walkdog.interfaces.restApi.user.dto.inputs.UpdateEmailRequest
import io.mine.walkdog.interfaces.restApi.user.dto.inputs.UpdateUserNameRequest
import io.mine.walkdog.interfaces.restApi.user.dto.outputs.UserListResponse
import io.mine.walkdog.interfaces.restApi.user.dto.outputs.UserResponse
import io.mine.walkdog.interfaces.restApi.user.mapper.UserRestMapper
import jakarta.validation.Valid
import jakarta.validation.constraints.Email
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/v1/user")
@Validated
class UserController(
    private val createUserUseCase: CreateUserUseCase,
    private val updateUserNameUseCase: UpdateUserNameUseCase,
    private val updateUserEmailUseCase: UpdateUserEmailUseCase,
    private val activateUserUseCase: ActivateUserUseCase,
    private val deactivateUserUseCase: DeactivateUserUseCase,
    private val getUserUseCase: GetUserUseCase,
    private val getUserByEmailUseCase: GetUserByEmailUseCase,
    private val searchUsersUseCase: SearchUsersUseCase,
    private val mapper: UserRestMapper
) {
    @PostMapping
    fun createUser(
        @Valid @RequestBody request: CreateUserRequest
    ): ResponseEntity<ApiResponse<UserResponse>> {
        val command = mapper.toCommand(request)
        val userDto = createUserUseCase.execute(command)
        val response = mapper.toResponse(userDto)

        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(ApiResponse.success(response, "User created successfully"))
    }

    /**
     * Get user by ID.
     * GET /api/v1/users/{userId}
     */
    @GetMapping("/{userId}")
    fun getUserById(
        @PathVariable userId: String
    ): ResponseEntity<ApiResponse<UserResponse>> {
        val query = mapper.toQuery(userId)
        val userDto = getUserUseCase.execute(query)
        val response = mapper.toResponse(userDto)

        return ResponseEntity.ok(ApiResponse.success(response))
    }

    /**
     * Get user by email.
     * GET /api/v1/users/email/{email}
     */
    @GetMapping("/email/{email}")
    fun getUserByEmail(
        @PathVariable @Email email: String
    ): ResponseEntity<ApiResponse<UserResponse>> {
        val query = mapper.toEmailQuery(email)
        val userDto = getUserByEmailUseCase.execute(query)
        val response = mapper.toResponse(userDto)

        return ResponseEntity.ok(ApiResponse.success(response))
    }

    /**
     * Search users by name.
     * GET /api/v1/users/search?q=searchTerm&page=0&size=20
     */
    @GetMapping("/search")
    fun searchUsers(
        @RequestParam("q") searchTerm: String,
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "20") size: Int
    ): ResponseEntity<ApiResponse<UserListResponse>> {
        val query = mapper.toQuery(searchTerm, page, size)
        val pageDto = searchUsersUseCase.execute(query)
        val response = mapper.toListResponse(pageDto)

        return ResponseEntity.ok(ApiResponse.success(response))
    }

    /**
     * Update user's name.
     * PUT /api/v1/users/{userId}/name
     */
    @PutMapping("/{userId}/name")
    fun updateUserName(
        @PathVariable userId: String,
        @Valid @RequestBody request: UpdateUserNameRequest
    ): ResponseEntity<ApiResponse<UserResponse>> {
        val command = mapper.toCommand(userId, request)
        val userDto = updateUserNameUseCase.execute(command)
        val response = mapper.toResponse(userDto)

        return ResponseEntity.ok(ApiResponse.success(response, "User name updated successfully"))
    }

    /**
     * Change user's email.
     * PUT /api/v1/users/{userId}/email
     */
    @PutMapping("/{userId}/email")
    fun updateUserEmail(
        @PathVariable userId: String,
        @Valid @RequestBody request: UpdateEmailRequest
    ): ResponseEntity<ApiResponse<UserResponse>> {
        val command = mapper.toCommand(userId, request)
        val userDto = updateUserEmailUseCase.execute(command)
        val response = mapper.toResponse(userDto)

        return ResponseEntity.ok(ApiResponse.success(response, "User email changed successfully"))
    }

    /**
     * Activate user.
     * POST /api/v1/users/{userId}/activate
     */
    @PostMapping("/{userId}/activate")
    fun activateUser(
        @PathVariable userId: String
    ): ResponseEntity<ApiResponse<UserResponse>> {
        val command = mapper.toActivateCommand(userId)
        val userDto = activateUserUseCase.execute(command)
        val response = mapper.toResponse(userDto)

        return ResponseEntity.ok(ApiResponse.success(response, "User activated successfully"))
    }

    /**
     * Deactivate user.
     * POST /api/v1/users/{userId}/deactivate
     */
    @PostMapping("/{userId}/deactivate")
    fun deactivateUser(
        @PathVariable userId: String
    ): ResponseEntity<ApiResponse<UserResponse>> {
        val command = mapper.toDeactivateCommand(userId)
        val userDto = deactivateUserUseCase.execute(command)
        val response = mapper.toResponse(userDto)

        return ResponseEntity.ok(ApiResponse.success(response, "User deactivated successfully"))
    }

    @GetMapping("/test/users")
    fun testUserApi(): ResponseEntity<ApiResponse<UserResponse>> {
        val query = mapper.toEmailQuery("test@test.com")
        val userDto = getUserByEmailUseCase.execute(query)
        val response = mapper.toResponse(userDto)

        return ResponseEntity.ok(ApiResponse.success(response, "testing api"))
    }
}
