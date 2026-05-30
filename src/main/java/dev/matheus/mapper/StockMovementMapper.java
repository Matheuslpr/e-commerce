package dev.matheus.mapper;

import dev.matheus.dto.StockMovementResponseDTO;
import dev.matheus.model.StockMovement;
import org.springframework.stereotype.Component;

@Component
public class StockMovementMapper {

    public StockMovementResponseDTO convertToDto(StockMovement stockMovement) {
        return new StockMovementResponseDTO(
                stockMovement.getId(),
                stockMovement.getProduct().getId(),
                stockMovement.getMovementType(),
                stockMovement.getQuantity()
        );
    }
}