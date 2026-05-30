package dev.matheus.service;

import dev.matheus.dto.StockMovementRequestDTO;
import dev.matheus.dto.StockMovementResponseDTO;
import dev.matheus.exceptions.BusinessException;
import dev.matheus.exceptions.ResourceNotFoundException;
import dev.matheus.mapper.StockMovementMapper;
import dev.matheus.model.Product;
import dev.matheus.model.StockMovement;
import dev.matheus.repository.ProductRepository;
import dev.matheus.repository.StockMovementRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class StockMovementService {

    private final StockMovementRepository repository;
    private final ProductRepository productRepository;
    private final ProductService productService;
    private final StockMovementMapper mapper;

    public StockMovementService(StockMovementRepository repository, ProductRepository productRepository, ProductService productService, StockMovementMapper mapper) {
        this.repository = repository;
        this.productRepository = productRepository;
        this.productService = productService;
        this.mapper = mapper;
    }

    public List<StockMovementResponseDTO> findAll(){
        return repository.findAll()
                .stream()
                .map(mapper::convertToDto)
                .collect(Collectors.toList());
    }

    public StockMovementResponseDTO findById(Long movementId){
        return repository.findById(movementId)
                .map(mapper::convertToDto)
                .orElseThrow(() -> new ResourceNotFoundException("Movimento de estoque não encontrado com o ID: " + movementId));
    }

    @Transactional
    public StockMovementResponseDTO createStockMovement(StockMovementRequestDTO dto) {
        Product product = productService.findById(dto.productId());

        switch (dto.movementType()){
            case PURCHASE -> addStock(product, dto.quantity());
            case SALE -> removedStock(product, dto.quantity());
        }

        StockMovement movement = new StockMovement();
        movement.setProduct(product);
        movement.setMovementType(dto.movementType());
        movement.setQuantity(dto.quantity());
        movement.setCreatedAt(LocalDateTime.now());

        StockMovement movementSaved = repository.save(movement);

        return mapper.convertToDto(movementSaved);
    }

    public void addStock(Product product, Integer quantity) {
        if(quantity <= 0){
            throw new BusinessException("Quantidade deve ser maior que zero");
        }

        product.setQuantity(product.getQuantity() + quantity);
        productRepository.save(product);
    }

    public void removedStock(Product product, Integer quantity) {
        if(quantity <= 0){
            throw new BusinessException("Quantidade deve ser maior que zero");
        }

        if(product.getQuantity() < quantity) {
            throw new BusinessException("Estoque insuficiente");
        }

        product.setQuantity(product.getQuantity() - quantity);
        productRepository.save(product);
    }
}