package com.jazz.simosa.controller;

import com.jazz.simosa.cqrs.command.SignUpCommand;
import com.jazz.simosa.cqrs.dto.UserDto;
import com.jazz.simosa.cqrs.handler.GetUserQueryHandler;
import com.jazz.simosa.cqrs.handler.SignUpCommandHandler;
import com.jazz.simosa.cqrs.query.GetUserQuery;
import com.jazz.simosa.dto.ApiRequest;
import com.jazz.simosa.dto.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private GetUserQueryHandler getUserQueryHandler;

    @Autowired
    private SignUpCommandHandler signUpCommandHandler;

    @PostMapping("/signup")
    @Operation(summary = "Sign UP API endpoint", description = "Processes the request and returns a response")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "User signed up successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ApiResponse.class))),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input")
    })
    public ResponseEntity<ApiResponse<String>> signUp(@RequestBody ApiRequest<SignUpCommand> request) {
        SignUpCommand originalCommand = request.getData();
        // Generate userId if not provided
        Long userId = originalCommand.getUserId() != null ? originalCommand.getUserId() : Math.abs(java.util.UUID.randomUUID().getMostSignificantBits());
        SignUpCommand command = new SignUpCommand(userId, originalCommand.getUsername(), originalCommand.getEmail(), originalCommand.getPassword());
        signUpCommandHandler.handle(command);
        ApiResponse<String> response = new ApiResponse<>(request.getChannel(), "User signed up successfully");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserDto>> getUser(@PathVariable Long id) {
        GetUserQuery query = new GetUserQuery(id);
        UserDto user = getUserQueryHandler.handle(query);
        ApiResponse<UserDto> response = new ApiResponse<>("web", user);
        return ResponseEntity.ok(response);
    }
}