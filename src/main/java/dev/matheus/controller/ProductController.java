package dev.matheus.controller;


import dev.matheus.doc.ProductControllerDoc;
import dev.matheus.dto.ProductCreate;
import dev.matheus.dto.ProductResponse;
import dev.matheus.dto.ProductUpdate;
import dev.matheus.mapper.ProductMapper;
import dev.matheus.model.Product;
import dev.matheus.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/products")
public class ProductController implements ProductControllerDoc {

    private final ProductService productService;
    private final  ProductMapper mapper;

    public ProductController(ProductService productService, ProductMapper mapper) {
        this.productService = productService;
        this.mapper = mapper;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<List<ProductResponse>> findAll() {
        List<ProductResponse> product = productService.findAll()
                .stream()
                .map(mapper::convertToResponseToDto)
                .collect(Collectors.toList());

        return ResponseEntity.ok(product);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<ProductResponse> findById(@PathVariable Long id) {
        Product product = productService.findById(id);
        return ResponseEntity.ok(mapper.convertToResponseToDto(product));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<ProductResponse> create(@RequestBody @Valid ProductCreate dto) {
        Product productSaved = productService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.convertToResponseToDto(productSaved));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<ProductResponse> update(@PathVariable Long id, @RequestBody @Valid ProductUpdate dto) {
        Product productUpdated = productService.update(id, dto);
        return ResponseEntity.ok(mapper.convertToResponseToDto(productUpdated));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.noContent().build();
    }
}