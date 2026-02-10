package com.jazz.simosa.cqrs.handler;

import com.jazz.simosa.cqrs.event.UserSignedUpEvent;
import com.jazz.simosa.cqrs.model.TblUser;
import com.jazz.simosa.cqrs.model.TblEventLog;
import com.jazz.simosa.cqrs.repository.UserRepository;
import com.jazz.simosa.cqrs.repository.EventLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class UserEventConsumer {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EventLogRepository eventLogRepository;

    @KafkaListener(topics = "user-events", groupId = "user-group")
    public void consumeUserSignedUpEvent(UserSignedUpEvent event) {
        // Save user to database
        TblUser user = new TblUser(event.getUserId(), event.getUsername(), event.getEmail(), event.getPassword());
        userRepository.save(user);

        // Update event status to PROCESSED using eventId
        Optional<TblEventLog> eventLogOpt = eventLogRepository.findById(event.getEventId());
        if (eventLogOpt.isPresent()) {
            TblEventLog eventLog = eventLogOpt.get();
            eventLog.setStatus("PROCESSED");
            eventLog.setProcessedAt(LocalDateTime.now());
            eventLogRepository.save(eventLog);
        }

        System.out.println("Consumed and saved user: " + event.getUsername());
    }
}