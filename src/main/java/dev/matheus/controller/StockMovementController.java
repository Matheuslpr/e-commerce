package dev.matheus.controller;


import dev.matheus.dto.StockMovementRequest;
import dev.matheus.dto.StockMovementResponse;
import dev.matheus.service.StockMovementService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/stock_movements")
public class StockMovementController {

    private StockMovementService service;

    public StockMovementController(StockMovementService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<StockMovementResponse>> getAll(){
        List<StockMovementResponse> movements = service.findAll();
        return ResponseEntity.ok(movements);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StockMovementResponse> getById(@PathVariable Long id){
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<StockMovementResponse> createStockMovement(@RequestBody @Valid StockMovementRequest dto) {
        return ResponseEntity.ok(service.createStockMovement(dto));
    }
}