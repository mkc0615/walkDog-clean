package io.mine.walkdog.config

import io.mine.walkdog.application.user.port.UserEventPublisher
import io.mine.walkdog.application.user.port.UserRepository
import io.mine.walkdog.application.user.usecase.*
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class UseCaseConfiguration {

    @Bean
    fun createUserUseCase(
        userRepository: UserRepository,
        eventPublisher: UserEventPublisher
    ): CreateUserUseCase {
        return CreateUserUseCase(userRepository, eventPublisher)
    }

    @Bean
    fun updateUserNameUseCase(
        userRepository: UserRepository,
        eventPublisher: UserEventPublisher
    ): UpdateUserNameUseCase {
        return UpdateUserNameUseCase(userRepository, eventPublisher)
    }

    @Bean
    fun changeUserEmailUseCase(
        userRepository: UserRepository,
        eventPublisher: UserEventPublisher
    ): UpdateUserEmailUseCase {
        return UpdateUserEmailUseCase(userRepository, eventPublisher)
    }

    @Bean
    fun activateUserUseCase(
        userRepository: UserRepository,
        eventPublisher: UserEventPublisher
    ): ActivateUserUseCase {
        return ActivateUserUseCase(userRepository, eventPublisher)
    }

    @Bean
    fun deactivateUserUseCase(
        userRepository: UserRepository,
        eventPublisher: UserEventPublisher
    ): DeactivateUserUseCase {
        return DeactivateUserUseCase(userRepository, eventPublisher)
    }

    @Bean
    fun getUserUseCase(
        userRepository: UserRepository
    ): GetUserUseCase {
        return GetUserUseCase(userRepository)
    }

    @Bean
    fun getUserByEmailUseCase(
        userRepository: UserRepository
    ): GetUserByEmailUseCase {
        return GetUserByEmailUseCase(userRepository)
    }

    @Bean
    fun searchUsersUseCase(
        userRepository: UserRepository
    ): SearchUsersUseCase {
        return SearchUsersUseCase(userRepository)
    }
}
