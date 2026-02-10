package com.jazz.simosa.cqrs.command;

public class SignUpCommand {
    private Long userId;
    private String username;
    private String email;
    private String password;

    public SignUpCommand(Long userId, String username, String email, String password) {
        this.userId = userId;
        this.username = username;
        this.email = email;
        this.password = password;
    }

    // Getters
    public Long getUserId() { return userId; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
}