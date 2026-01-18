package io.mine.walkdog.domain.common

import java.time.Instant
import java.util.UUID

interface DomainEvent {
    val eventId: String
    val occurredAt: Instant
}

abstract class BaseDomainEvent : DomainEvent {
    override val eventId: String = UUID.randomUUID().toString()
    override val occurredAt: Instant = Instant.now()
}
