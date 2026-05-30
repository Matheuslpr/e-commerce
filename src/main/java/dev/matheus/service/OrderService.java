package dev.matheus.service;

import dev.matheus.dto.OrderCreateDTO;
import dev.matheus.exceptions.BusinessException;
import dev.matheus.model.Order;
import dev.matheus.model.OrderItem;
import dev.matheus.model.Product;
import dev.matheus.repository.OrderRepository;
import dev.matheus.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class OrderService {

    private final OrderRepository repository;
    private final ProductService productService;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository repository, ProductService productService, ProductRepository productRepository) {
        this.repository = repository;
        this.productService = productService;
        this.productRepository = productRepository;
    }

    @Transactional
    public Order create(OrderCreateDTO dto) {
        Order order = new Order();

        BigDecimal total = BigDecimal.ZERO;

        for (OrderCreateDTO.OrderItemDTO itemDto : dto.items()) {
            Product product = productService.findById(itemDto.productId());

            if (itemDto.quantity() <= 0) {
                throw new BusinessException("Quantidade deve ser maior que zero");
            }

            if (product.getQuantity() < itemDto.quantity()) {
                throw new BusinessException("Estoque insuficiente para o produto: " + product.getNameProduct());
            }

            BigDecimal unitPrice = product.getPrice();
            BigDecimal quantity = BigDecimal.valueOf(itemDto.quantity());
            BigDecimal subtotal = unitPrice.multiply(quantity);

            OrderItem orderItem = new OrderItem();
            orderItem.setProduct(product);
            orderItem.setQuantity(itemDto.quantity());
            orderItem.setUnitPrice(unitPrice);
            orderItem.setOrder(order);

            order.getItems().add(orderItem);

            product.setQuantity(product.getQuantity() - itemDto.quantity());
            productRepository.save(product);

            total = total.add(subtotal);
        }

        order.setTotalPrice(total);

        Order saved = repository.save(order);

        return saved;
    }
}
