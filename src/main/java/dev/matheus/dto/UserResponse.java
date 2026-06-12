package dev.matheus.dto;

import dev.matheus.model.enums.UserRole;

public record UserResponse(
        Long id,
        String username,
        String email,
        UserRole role
) {}