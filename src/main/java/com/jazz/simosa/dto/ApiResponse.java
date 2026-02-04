package com.jazz.simosa.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "API Response wrapper")
public class ApiResponse<T> {
    @Schema(description = "Channel identifier", example = "test-channel")
    private String channel;

    @Schema(description = "Response data payload")
    private T data;

    public ApiResponse() {
    }

    public ApiResponse(String channel, T data) {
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