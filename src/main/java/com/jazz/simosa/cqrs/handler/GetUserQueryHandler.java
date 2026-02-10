package com.jazz.simosa.cqrs.handler;

import com.jazz.simosa.cqrs.model.TblUser;
import com.jazz.simosa.cqrs.dto.UserDto;
import com.jazz.simosa.cqrs.query.GetUserQuery;
import com.jazz.simosa.cqrs.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GetUserQueryHandler {
    @Autowired
    private UserRepository userRepository;

    public UserDto handle(GetUserQuery query) {
        TblUser user = userRepository.findById(query.getUserId())
            .orElseThrow(() -> new IllegalArgumentException("User not found"));
        return new UserDto(user.getUserId(), user.getUsername(), user.getEmail());
    }
}