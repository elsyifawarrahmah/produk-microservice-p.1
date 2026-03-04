package com.syifa.produk.service;

import com.syifa.produk.dto.OrderItemRequest;
import com.syifa.produk.dto.OrderItemResponse;
import com.syifa.produk.dto.OrderRequest;
import com.syifa.produk.dto.OrderResponse;
import com.syifa.produk.model.Order;
import com.syifa.produk.model.OrderItem;
import com.syifa.produk.model.Pelanggan;
import com.syifa.produk.model.Produk;
import com.syifa.produk.repository.OrderRepository;
import com.syifa.produk.repository.PelangganRepository;
import com.syifa.produk.repository.ProdukRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final PelangganRepository pelangganRepository;
    private final ProdukRepository produkRepository;

    public OrderService(OrderRepository orderRepository, PelangganRepository pelangganRepository, ProdukRepository produkRepository) {
        this.orderRepository = orderRepository;
        this.pelangganRepository = pelangganRepository;
        this.produkRepository = produkRepository;
    }

    public OrderResponse createOrder(OrderRequest request) {
        Pelanggan pelanggan = pelangganRepository.findById(request.getPelangganId()).orElse(null);
        if (pelanggan == null) return null;

        Order order = new Order();
        order.setPelanggan(pelanggan);
        order.setCreatedAt(LocalDateTime.now());

        List<OrderItem> items = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        for (OrderItemRequest it : request.getItems()) {
            Produk produk = produkRepository.findById(it.getProdukId()).orElse(null);
            if (produk == null) continue;
            OrderItem oi = new OrderItem();
            oi.setOrder(order);
            oi.setProduk(produk);
            int qty = it.getQuantity() != null ? it.getQuantity() : 0;
            oi.setQuantity(qty);
            BigDecimal price = produk.getHarga() != null ? produk.getHarga() : BigDecimal.ZERO;
            oi.setPrice(price);
            BigDecimal subtotal = price.multiply(BigDecimal.valueOf(qty));
            oi.setSubtotal(subtotal);
            items.add(oi);
            total = total.add(subtotal);
        }

        order.setItems(items);
        order.setTotal(total);

        Order saved = orderRepository.save(order);

        OrderResponse resp = new OrderResponse();
        resp.setOrderId(saved.getId());
        resp.setPelangganId(saved.getPelanggan().getIdPelanggan());
        List<OrderItemResponse> respItems = new ArrayList<>();
        for (OrderItem oi : saved.getItems()) {
            OrderItemResponse rir = new OrderItemResponse();
            rir.setProdukId(oi.getProduk().getId());
            rir.setPrice(oi.getPrice());
            rir.setQuantity(oi.getQuantity());
            rir.setSubtotal(oi.getSubtotal());
            respItems.add(rir);
        }
        resp.setItems(respItems);
        resp.setTotal(saved.getTotal());

        return resp;
    }

    public OrderResponse getOrder(Long id) {
        return orderRepository.findById(id).map(saved -> {
            OrderResponse resp = new OrderResponse();
            resp.setOrderId(saved.getId());
            resp.setPelangganId(saved.getPelanggan() != null ? saved.getPelanggan().getIdPelanggan() : null);
            List<OrderItemResponse> respItems = new ArrayList<>();
            for (OrderItem oi : saved.getItems()) {
                OrderItemResponse rir = new OrderItemResponse();
                rir.setProdukId(oi.getProduk() != null ? oi.getProduk().getId() : null);
                rir.setPrice(oi.getPrice());
                rir.setQuantity(oi.getQuantity());
                rir.setSubtotal(oi.getSubtotal());
                respItems.add(rir);
            }
            resp.setItems(respItems);
            resp.setTotal(saved.getTotal());
            return resp;
        }).orElse(null);
    }

    public List<OrderResponse> getOrdersByPelanggan(Long pelangganId) {
        List<Order> orders = orderRepository.findByPelanggan_IdPelanggan(pelangganId);
        List<OrderResponse> out = new ArrayList<>();
        for (Order saved : orders) {
            OrderResponse resp = new OrderResponse();
            resp.setOrderId(saved.getId());
            resp.setPelangganId(saved.getPelanggan() != null ? saved.getPelanggan().getIdPelanggan() : null);
            List<OrderItemResponse> respItems = new ArrayList<>();
            for (OrderItem oi : saved.getItems()) {
                OrderItemResponse rir = new OrderItemResponse();
                rir.setProdukId(oi.getProduk() != null ? oi.getProduk().getId() : null);
                rir.setPrice(oi.getPrice());
                rir.setQuantity(oi.getQuantity());
                rir.setSubtotal(oi.getSubtotal());
                respItems.add(rir);
            }
            resp.setItems(respItems);
            resp.setTotal(saved.getTotal());
            out.add(resp);
        }
        return out;
    }

    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }
}
