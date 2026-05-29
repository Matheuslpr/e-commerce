package dev.matheus.dto;

import java.math.BigDecimal;

public record ProductUpdateDTO(
        String nameProduct,
        String description,
        BigDecimal price,
        Integer quantity
) {}