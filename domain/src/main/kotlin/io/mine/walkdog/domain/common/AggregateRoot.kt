package io.mine.walkdog.domain.common

abstract class AggregateRoot<ID> : Entity<ID>() {
    private val _domainEvents = mutableListOf<DomainEvent>()

    val domainEvents: List<DomainEvent> get() = _domainEvents.toList()

    protected  fun addDomainEvent(domainEvent: DomainEvent) {
        _domainEvents.add(domainEvent)
    }

    fun clearDomainEvents() {
        _domainEvents.clear()
    }
}