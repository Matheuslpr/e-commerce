package dev.matheus.service;

import dev.matheus.dto.StockMovementRequest;
import dev.matheus.dto.StockMovementResponse;
import dev.matheus.exceptions.BusinessException;
import dev.matheus.exceptions.ResourceNotFoundException;
import dev.matheus.mapper.StockMovementMapper;
import dev.matheus.model.Product;
import dev.matheus.model.StockMovement;
import dev.matheus.repository.StockMovementRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class StockMovementService {

    private final StockMovementRepository repository;
    private final ProductService productService;
    private final StockMovementMapper mapper;

    public StockMovementService(StockMovementRepository repository, ProductService productService, StockMovementMapper mapper) {
        this.repository = repository;
        this.productService = productService;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<StockMovementResponse> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::convertToDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public StockMovementResponse findById(Long movementId) {
        return repository.findById(movementId)
                .map(mapper::convertToDto)
                .orElseThrow(() -> new ResourceNotFoundException("Movimento de estoque não encontrado com o ID: " + movementId));
    }

    @Transactional
    public StockMovementResponse createStockMovement(StockMovementRequest dto) {
        if (dto.quantity() <= 0) {
            throw new BusinessException("Quantidade deve ser maior que zero");
        }

        Product product = productService.findById(dto.productId());

        switch (dto.movementType()) {
            case PURCHASE -> productService.increaseStock(product, dto.quantity());
            case SALE -> {
                if (product.getQuantity() < dto.quantity()) {
                    throw new BusinessException("Estoque insuficiente");
                }
                productService.decreaseStock(product, dto.quantity());
            }
        }
        StockMovement movement = new StockMovement();
        movement.setProduct(product);
        movement.setMovementType(dto.movementType());
        movement.setQuantity(dto.quantity());

        return mapper.convertToDto(repository.save(movement));
    }
    public void addStock(Product product, Integer quantity) {
        if (quantity <= 0) throw new BusinessException("Quantidade deve ser maior que zero");
        product.setQuantity(product.getQuantity() + quantity);

    }

    public void removedStock(Product product, Integer quantity) {
        if (quantity <= 0) throw new BusinessException("Quantidade deve ser maior que zero");
        if (product.getQuantity() < quantity) throw new BusinessException("Estoque insuficiente");
        product.setQuantity(product.getQuantity() - quantity);
    }
}
