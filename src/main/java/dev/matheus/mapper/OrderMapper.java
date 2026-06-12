package dev.matheus.mapper;

import dev.matheus.dto.OrderResponse;
import dev.matheus.model.Order;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.stream.Collectors;

@Component
public class OrderMapper {

    public OrderResponse convertToDto(Order order) {
        var items = order.getItems()
                .stream()
                .map(item -> new OrderResponse.OrderItemResponseDTO(
                        item.getProduct().getId(),
                        item.getProduct().getNameProduct(),
                        item.getUnitPrice(),
                        item.getQuantity(),
                        item.getUnitPrice().multiply(BigDecimal.valueOf(item.getQuantity()))
                ))
                .collect(Collectors.toList());

        return new OrderResponse(
                order.getId(),
                items,
                order.getTotalPrice(),
                order.getCreatedAt()
        );
    }
}