package dev.matheus.dto;

import java.math.BigDecimal;

public record ProductResponse(
        Long id,
        String nameProduct,
        String description,
        BigDecimal price,
        Integer quantity
) {}