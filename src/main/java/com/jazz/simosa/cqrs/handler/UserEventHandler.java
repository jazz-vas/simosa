package com.jazz.simosa.cqrs.handler;

import com.jazz.simosa.cqrs.event.UserSignedUpEvent;
import com.jazz.simosa.cqrs.model.TblUser;
import com.jazz.simosa.cqrs.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class UserEventHandler {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private KafkaTemplate<String, UserSignedUpEvent> kafkaTemplate;

    public void handleUserSignUp(UserSignedUpEvent event) {
        // Publish event to Kafka for external systems
        kafkaTemplate.send("user-events", event);

        // Handle the event, e.g., send welcome email, log, etc.
        System.out.println("User signed up: " + event.getUsername() + " (" + event.getEmail() + ") at " + event.getTimestamp());
        // In a real application, you might send an email here
    }
}