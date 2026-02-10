package com.jazz.simosa.cqrs.event;

import java.time.LocalDateTime;

public class UserSignedUpEvent {
    private Long eventId;
    private String username;
    private String email;
    private String password;
    private LocalDateTime timestamp;

    public UserSignedUpEvent() {
    }

    public UserSignedUpEvent(Long eventId, String username, String email, String password) {
        this.eventId = eventId;
        this.username = username;
        this.email = email;
        this.password = password;
        this.timestamp = LocalDateTime.now();
    }

    // Getters
    public Long getEventId() { return eventId; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public LocalDateTime getTimestamp() { return timestamp; }
}