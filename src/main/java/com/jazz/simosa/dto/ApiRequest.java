package com.jazz.simosa.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "API Request wrapper")
public class ApiRequest<T> {
    @Schema(description = "Channel identifier", example = "test-channel")
    private String channel;

    @Schema(description = "Request data payload")
    private T data;

    public ApiRequest() {
    }

    public ApiRequest(String channel, T data) {
        this.channel = channel;
        this.data = data;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}