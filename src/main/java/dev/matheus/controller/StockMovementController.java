package dev.matheus.controller;


import dev.matheus.doc.StockMovementControllerDoc;
import dev.matheus.dto.StockMovementRequest;
import dev.matheus.dto.StockMovementResponse;
import dev.matheus.service.StockMovementService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/stock_movements")
public class StockMovementController implements StockMovementControllerDoc {

    private final StockMovementService service;

    public StockMovementController(StockMovementService service) {
        this.service = service;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<List<StockMovementResponse>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<StockMovementResponse> getById(@PathVariable Long id){
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<StockMovementResponse> createStockMovement(@RequestBody @Valid StockMovementRequest dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createStockMovement(dto));
    }
}