package com.jazz.simosa.cqrs.query;

public class GetUserQuery {
    private Long userId;

    public GetUserQuery(Long userId) {
        this.userId = userId;
    }

    public Long getUserId() { return userId; }
}