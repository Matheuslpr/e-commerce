package dev.matheus.dto;

import java.math.BigDecimal;

public record ProductUpdate(
        String nameProduct,
        String description,
        BigDecimal price,
        Integer quantity
) {}