package dev.matheus.dto;

import dev.matheus.model.enums.MovementType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record StockMovementRequestDTO(
        @NotNull MovementType movementType,
        @NotNull @Positive Long productId,
        @NotNull Integer quantity
) {
}