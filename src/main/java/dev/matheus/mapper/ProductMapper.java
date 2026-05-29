package dev.matheus.mapper;

import dev.matheus.dto.ProductResponseDTO;
import dev.matheus.model.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public ProductResponseDTO convertToResponseToDto(Product product){
        return new ProductResponseDTO(
                product.getId(),
                product.getNameProduct(),
                product.getDescription(),
                product.getPrice(),
                product.getQuantity()
        );
    }
}