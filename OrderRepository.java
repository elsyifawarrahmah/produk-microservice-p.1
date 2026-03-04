package com.syifa.produk.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.syifa.produk.model.Order;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
	List<Order> findByPelanggan_IdPelanggan(Long pelangganId);
}
