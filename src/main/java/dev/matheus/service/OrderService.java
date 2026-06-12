package dev.matheus.service;

import dev.matheus.dto.OrderCreate;
import dev.matheus.exceptions.BusinessException;
import dev.matheus.exceptions.ResourceNotFoundException;
import dev.matheus.model.Order;
import dev.matheus.model.OrderItem;
import dev.matheus.model.Product;
import dev.matheus.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repository;
    private final ProductService productService;

    public OrderService(OrderRepository repository, ProductService productService) {
        this.repository = repository;
        this.productService = productService;

    }

    @Transactional(readOnly = true)
    public List<Order> findAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Order findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido não encontrado com o ID: " + id));
    }

    @Transactional
    public Order create(OrderCreate dto) {
        Order order = new Order();
        BigDecimal total = BigDecimal.ZERO;

        for (OrderCreate.OrderItemDTO itemDto : dto.items()) {
            Product product = productService.findById(itemDto.productId());

            if (product.getQuantity() < itemDto.quantity()) {
                throw new BusinessException("Estoque insuficiente para o produto: " + product.getNameProduct());
            }

            BigDecimal unitPrice = product.getPrice();
            BigDecimal subtotal = unitPrice.multiply(BigDecimal.valueOf(itemDto.quantity()));

            OrderItem orderItem = new OrderItem();
            orderItem.setProduct(product);
            orderItem.setQuantity(itemDto.quantity());
            orderItem.setUnitPrice(unitPrice);
            orderItem.setOrder(order);

            order.getItems().add(orderItem);
            productService.decreaseStock(product, itemDto.quantity());
            total = total.add(subtotal);
        }

        order.setTotalPrice(total);
        return repository.save(order);
    }
}