package dev.matheus.dto;

import dev.matheus.model.enums.MovementType;

import java.time.LocalDateTime;

public record StockMovementResponse(
        Long movementId,
        Long productId,
        MovementType movementType,
        Integer quantity,
        LocalDateTime createdAt
) {
}