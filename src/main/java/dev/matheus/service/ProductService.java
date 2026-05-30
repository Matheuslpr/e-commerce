package dev.matheus.service;

import dev.matheus.dto.ProductCreate;
import dev.matheus.dto.ProductUpdate;
import dev.matheus.exceptions.ResourceNotFoundException;
import dev.matheus.model.Product;
import dev.matheus.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> findAll() {
        return repository.findAll();
    }

    public Product findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado com o ID: " + id));
    }

    public Product create(ProductCreate dto) {
        Product newProduct = new Product();

        newProduct.setNameProduct(dto.nameProduct());
        newProduct.setDescription(dto.description());
        newProduct.setPrice(dto.price());
        newProduct.setQuantity(dto.quantity());

        return repository.save(newProduct);
    }

    public Product update(Long id, ProductUpdate dto) {
        Product productFound = findById(id);

        if(dto.nameProduct() != null && !dto.nameProduct().isBlank()) productFound.setNameProduct(dto.nameProduct());
        if(dto.description() != null && !dto.description().isBlank()) productFound.setDescription(dto.description());
        if(dto.price() != null) productFound.setPrice(dto.price());
        if(dto.quantity() != null) productFound.setQuantity(dto.quantity());

        return repository.save(productFound);
    }

    public void delete(Long id) {
        Product productFound = findById(id);
        repository.delete(productFound);
    }
}
