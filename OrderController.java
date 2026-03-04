package com.syifa.produk.controller;

import com.syifa.produk.dto.OrderRequest;
import com.syifa.produk.dto.OrderResponse;
import com.syifa.produk.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/order")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@RequestBody OrderRequest request) {
        OrderResponse resp = orderService.createOrder(request);
        if (resp == null) return ResponseEntity.badRequest().build();
        return ResponseEntity.ok(resp);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> getOrder(@PathVariable Long id) {
        OrderResponse resp = orderService.getOrder(id);
        return resp != null ? ResponseEntity.ok(resp) : ResponseEntity.notFound().build();
    }

    @GetMapping("/pelanggan/{pelangganId}")
    public ResponseEntity<java.util.List<OrderResponse>> getOrdersByPelanggan(@PathVariable Long pelangganId) {
        java.util.List<OrderResponse> list = orderService.getOrdersByPelanggan(pelangganId);
        return ResponseEntity.ok(list);
    }
}

