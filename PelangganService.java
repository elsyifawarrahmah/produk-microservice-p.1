package com.syifa.produk.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.syifa.produk.model.Pelanggan;
import com.syifa.produk.repository.PelangganRepository;

@Service
public class PelangganService {
    private final PelangganRepository pelangganRepository;

    public PelangganService(PelangganRepository pelangganRepository) {
        this.pelangganRepository = pelangganRepository;
    }

    public List<Pelanggan> getAllPelanggan() {
        return pelangganRepository.findAll();
    }

    public Pelanggan getPelangganById(Long id) {
        return pelangganRepository.findById(id).orElse(null);
    }

    public Pelanggan savePelanggan(Pelanggan pelanggan) {
        return pelangganRepository.save(pelanggan);
    }

    public Pelanggan updatePelanggan(Long id, Pelanggan pelanggan) {
        return pelangganRepository.findById(id)
                .map(existing -> {
                    existing.setNama(pelanggan.getNama());
                    existing.setAlamat(pelanggan.getAlamat());
                    return pelangganRepository.save(existing);
                })
                .orElse(null);
    }

    public void deletePelanggan(Long id) {
        pelangganRepository.deleteById(id);
    }
}