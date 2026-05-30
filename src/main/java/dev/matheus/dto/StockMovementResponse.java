package dev.matheus.dto;

import dev.matheus.model.enums.MovementType;

public record StockMovementResponse(
        Long movementId,
        Long productId,
        MovementType movementType,
        Integer quantity
) {
}