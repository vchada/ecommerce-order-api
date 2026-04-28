package com.vchada.orders;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@SpringBootApplication
public class EcommerceOrderApplication {
    public static void main(String[] args) {
        SpringApplication.run(EcommerceOrderApplication.class, args);
    }
}

@RestController
@RequestMapping("/api/orders")
class OrderController {
    private final List<Order> orders = new ArrayList<>();
    private final List<OrderEvent> events = new ArrayList<>();

    @GetMapping
    List<Order> orders() {
        return orders;
    }

    @GetMapping("/events")
    List<OrderEvent> events() {
        return events;
    }

    @PostMapping
    Order create(@Valid @RequestBody OrderRequest request) {
        Order order = new Order(UUID.randomUUID().toString(), request.sku(), request.quantity(), request.unitPrice(), "CREATED");
        orders.add(order);
        events.add(new OrderEvent("OrderCreated", order.id(), Instant.now()));
        return order;
    }

    @PatchMapping("/{id}/cancel")
    Order cancel(@PathVariable String id) {
        Order current = orders.stream().filter(order -> order.id().equals(id)).findFirst().orElseThrow();
        Order cancelled = new Order(current.id(), current.sku(), current.quantity(), current.unitPrice(), "CANCELLED");
        orders.remove(current);
        orders.add(cancelled);
        events.add(new OrderEvent("OrderCancelled", id, Instant.now()));
        return cancelled;
    }

    record Order(String id, String sku, int quantity, BigDecimal unitPrice, String status) {
    }

    record OrderRequest(@NotBlank String sku, @Min(1) int quantity, BigDecimal unitPrice) {
    }

    record OrderEvent(String type, String orderId, Instant createdAt) {
    }
}
