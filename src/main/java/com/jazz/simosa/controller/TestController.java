package com.jazz.simosa.controller;

import com.jazz.simosa.dto.ApiRequest;
import com.jazz.simosa.dto.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/test")
@Tag(name = "Test API", description = "Test endpoints for API request/response")
public class TestController {

    @PostMapping
    @Operation(summary = "Test API endpoint", description = "Processes the request and returns a response")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Successful operation",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input")
    })
    public ApiResponse<String> testApi(@RequestBody ApiRequest<String> request) {
        // Simple echo response
        return new ApiResponse<>(request.getChannel(), "Processed: " + request.getData());
    }
}