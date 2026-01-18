package io.mine.walkdog.application.user.port

import io.mine.walkdog.domain.common.DomainEvent

interface UserEventPublisher {
    fun publish(events: List<DomainEvent>)

    fun publish(event: DomainEvent) {
        publish(listOf(event))
    }
}
