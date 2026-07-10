package dev.matheus.controller;

import dev.matheus.doc.OrderControllerDoc;
import dev.matheus.dto.OrderCreate;
import dev.matheus.dto.OrderResponse;
import dev.matheus.mapper.OrderMapper;
import dev.matheus.model.Order;
import dev.matheus.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/orders")
public class OrderController implements OrderControllerDoc {

    private final OrderService service;
    private final OrderMapper mapper;

    public OrderController(OrderService service, OrderMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<List<OrderResponse>> findAll() {
        List<OrderResponse> orders = service.findAll()
                .stream()
                .map(mapper::convertToDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<OrderResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(mapper.convertToDto(service.findById(id)));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<OrderResponse> create(@RequestBody @Valid OrderCreate dto) {
        Order orderCreated = service.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.convertToDto(orderCreated));
    }
}