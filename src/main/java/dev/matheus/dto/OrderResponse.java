package dev.matheus.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record OrderResponse(
        Long id,
        List<OrderItemResponseDTO> items,
        BigDecimal totalPrice,
        LocalDateTime createdAt

) {
    public record OrderItemResponseDTO(
            Long productId,
            String productName,
            BigDecimal unitPrice,
            Integer quantity,
            BigDecimal subtotal
    ) {}
}