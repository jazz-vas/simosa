package com.jazz.simosa.cqrs.service;

import com.jazz.simosa.cqrs.model.enums.EventLogStatus;
import com.jazz.simosa.cqrs.repository.EventLogRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class EventLogService {

    private final EventLogRepository eventLogRepository;

    public EventLogService(EventLogRepository eventLogRepository) {
        this.eventLogRepository = eventLogRepository;
    }

    public void markFailed(Long eventId) {
        if (eventId == null) {
            return;
        }
        eventLogRepository.findById(eventId).ifPresent(eventLog -> {
            eventLog.setStatus(EventLogStatus.FAILED.name());
            eventLog.setProcessedAt(LocalDateTime.now());
            eventLogRepository.save(eventLog);
        });
    }
}


