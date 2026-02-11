package com.jazz.simosa.cqrs.handler;

import com.jazz.simosa.cqrs.command.SignUpCommand;
import com.jazz.simosa.cqrs.event.UserSignedUpEvent;
import com.jazz.simosa.cqrs.model.enums.EventLogStatus;
import com.jazz.simosa.cqrs.model.enums.EventType;
import com.jazz.simosa.cqrs.repository.UserRepository;
import com.jazz.simosa.cqrs.repository.EventLogRepository;
import com.jazz.simosa.cqrs.model.TblEventLog;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jazz.simosa.exception.RecordAlreadyExistsException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SignUpCommandHandler {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EventLogRepository eventLogRepository;

    @Autowired
    private UserEventHandler userEventHandler;

    @Autowired
    private ObjectMapper objectMapper;

    public void handle(SignUpCommand command) {
        // Check for existing user
        if (userRepository.findByEmail(command.getEmail()).isPresent() ||
            userRepository.findByUsername(command.getUsername()).isPresent()) {
            throw new RecordAlreadyExistsException("User already exists");
        }

        // Check if event is already in queue using username
        if (eventLogRepository.findByUsernameAndEventTypeAndStatus(command.getUsername(), EventType.USER_SIGNED_UP.name(), EventLogStatus.FAILED.name()).isPresent() ||
            eventLogRepository.findByUsernameAndEventTypeAndStatus(command.getUsername(), EventType.USER_SIGNED_UP.name(), EventLogStatus.PROCESSED.name()).isPresent()) {
            throw new RecordAlreadyExistsException("Event already exists in queue for this user");
        }

        // Serialize event data (without eventId)
        UserSignedUpEvent tempEvent = new UserSignedUpEvent(null, command.getUsername(), command.getEmail(), command.getPassword());
        String eventData;
        try {
            eventData = objectMapper.writeValueAsString(tempEvent);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize event", e);
        }

        // Log event to database first to get the auto-generated ID
        TblEventLog eventLog = new TblEventLog(EventType.USER_SIGNED_UP.name(), command.getUsername(), eventData);
        eventLog = eventLogRepository.save(eventLog);
        Long eventId = eventLog.getEventId();

        // Create event with the generated eventId
        UserSignedUpEvent event = new UserSignedUpEvent(eventId, command.getUsername(), command.getEmail(), command.getPassword());

        // Update the event data with the correct eventId
        try {
            eventData = objectMapper.writeValueAsString(event);
            eventLog.setEventData(eventData);
            eventLogRepository.save(eventLog);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize event", e);
        }

        // Handle the event
        userEventHandler.handleUserSignUp(event);
    }
}