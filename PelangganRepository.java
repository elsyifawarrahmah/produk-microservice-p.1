package com.syifa.produk.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.syifa.produk.model.Pelanggan;

public interface PelangganRepository extends JpaRepository<Pelanggan, Long> {
}