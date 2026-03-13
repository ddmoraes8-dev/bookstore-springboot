package br.com.bookstore.controller;

import br.com.bookstore.dto.order.CreateOrderRequest;
import br.com.bookstore.dto.order.OrderResponse;
import br.com.bookstore.dto.order.UpdateOrderStatusRequest;
import br.com.bookstore.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/from-cart/{customerId}")
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse createFromCart(@PathVariable Long customerId,
                                        @Valid @RequestBody CreateOrderRequest request) {
        return orderService.createFromCart(customerId, request);
    }

    @GetMapping("/{id}")
    public OrderResponse findById(@PathVariable Long id) {
        return orderService.findById(id);
    }

    @GetMapping
    public List<OrderResponse> findAll() {
        return orderService.findAll();
    }

    @PatchMapping("/{id}/status")
    public OrderResponse updateStatus(@PathVariable Long id,
                                      @Valid @RequestBody UpdateOrderStatusRequest request) {
        return orderService.updateStatus(id, request.status());
    }
}
