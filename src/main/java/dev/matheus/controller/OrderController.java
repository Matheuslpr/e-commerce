package dev.matheus.controller;

import dev.matheus.dto.OrderCreate;
import dev.matheus.dto.OrderResponse;
import dev.matheus.mapper.OrderMapper;
import dev.matheus.model.Order;
import dev.matheus.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;
    private final OrderMapper mapper;

    public OrderController(OrderService service, OrderMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<OrderResponse> create(@RequestBody @Valid OrderCreate dto) {
        Order orderCreated = service.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.convertToDto(orderCreated));
    }
}