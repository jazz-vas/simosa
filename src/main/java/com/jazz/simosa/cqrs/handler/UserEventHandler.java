package com.jazz.simosa.cqrs.handler;

import com.jazz.simosa.cqrs.event.UserSignedUpEvent;
import com.jazz.simosa.exception.EventPublishFailedException;
import com.jazz.simosa.cqrs.service.EventLogService;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class UserEventHandler {

    private final KafkaTemplate<String, UserSignedUpEvent> kafkaTemplate;

    private final EventLogService eventLogService;

    public UserEventHandler(KafkaTemplate<String, UserSignedUpEvent> kafkaTemplate, EventLogService eventLogService) {
        this.kafkaTemplate = kafkaTemplate;
        this.eventLogService = eventLogService;
    }

    public void handleUserSignUp(UserSignedUpEvent event) {
        // Publish event to Kafka for external systems
        try {
            kafkaTemplate.send("user-events", event);
//                    .whenComplete((result, ex) -> {
//                        if (ex != null) {
//                            markEventStatus(event.getEventId(), "FAILED");
//                        }
//                    });
        } catch (RuntimeException ex) {
            // If send throws before returning a future, we still want to mark FAILED.
            // Method to be executed later via scheduler
            eventLogService.markFailed(event.getEventId());
            throw new EventPublishFailedException("Event publish failed", ex);
        }

        // Handle the event, e.g., send welcome email, log, etc.
        System.out.println("User signed up: " + event.getUsername() + " (" + event.getEmail() + ") at " + event.getTimestamp());
        // In a real application, you might send an email here
    }
}
