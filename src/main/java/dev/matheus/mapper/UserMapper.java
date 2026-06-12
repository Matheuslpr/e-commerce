package dev.matheus.mapper;

import dev.matheus.dto.UserResponse;
import dev.matheus.model.Users;
import org.springframework.stereotype.Component;


@Component
public class UserMapper {
    public UserResponse convertToResponseToDto(Users user) {
        return new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getRole()
       );
    }
}

