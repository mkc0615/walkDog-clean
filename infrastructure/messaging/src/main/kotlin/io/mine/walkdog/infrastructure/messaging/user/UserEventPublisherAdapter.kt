package io.mine.walkdog.infrastructure.messaging.user

import com.fasterxml.jackson.databind.ObjectMapper
import io.mine.walkdog.application.user.port.UserEventPublisher
import io.mine.walkdog.domain.common.DomainEvent
import org.slf4j.LoggerFactory
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.stereotype.Component

@Component
class UserEventPublisherAdapter(
    private val kafkaTemplate: KafkaTemplate<String, String>,
    private  val objectMapper: ObjectMapper
) : UserEventPublisher {

    private val logger = LoggerFactory.getLogger(javaClass)

    override fun publish(events: List<DomainEvent>) {
        events.forEach { event ->
            try {
                val eventJson = objectMapper.writeValueAsString(event)

                kafkaTemplate.send(USER_EVENTS_TOPIC, event.eventId, eventJson)
                    .whenComplete { result, ex ->
                        if (ex == null) {
                            logger.info(
                                "Published event: ${event::class.simpleName} with ID: ${event.eventId}"
                            )
                        } else {
                            logger.error(
                                "Failed to publish event: ${event::class.simpleName} with ID: ${event.eventId}",
                                ex
                            )
                        }
                    }
            } catch (ex: Exception) {
                logger.error("Error serializing event: ${event::class.simpleName}", ex)
            }
        }
    }

    companion object {
        private const val USER_EVENTS_TOPIC = "user-events"
    }
}