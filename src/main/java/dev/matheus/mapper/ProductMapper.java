package dev.matheus.mapper;

import dev.matheus.dto.ProductResponse;
import dev.matheus.model.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public ProductResponse convertToResponseToDto(Product product){
        return new ProductResponse(
                product.getId(),
                product.getNameProduct(),
                product.getDescription(),
                product.getPrice(),
                product.getQuantity()
        );
    }
}