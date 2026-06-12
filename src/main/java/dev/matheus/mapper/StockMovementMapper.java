package dev.matheus.mapper;

import dev.matheus.dto.StockMovementResponse;
import dev.matheus.model.StockMovement;
import org.springframework.stereotype.Component;

@Component
public class StockMovementMapper {

    public StockMovementResponse convertToDto(StockMovement stockMovement) {
        return new StockMovementResponse(
                stockMovement.getId(),
                stockMovement.getProduct().getId(),
                stockMovement.getMovementType(),
                stockMovement.getQuantity(),
                stockMovement.getCreatedAt()
        );
    }
}