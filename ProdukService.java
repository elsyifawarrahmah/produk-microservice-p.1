package com.syifa.produk.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.syifa.produk.model.Produk;
import com.syifa.produk.repository.ProdukRepository;

@Service
public class ProdukService {
    private final ProdukRepository produkRepository;

    public ProdukService(ProdukRepository produkRepository) {
        this.produkRepository = produkRepository;
    }

    public List<Produk> getAllProduks(){
        return produkRepository.findAll();
    }

    public Produk getProdukById(Long id){
        return produkRepository.findById(id).orElse(null);
    }

    public Produk createProduk(Produk produk){
        return produkRepository.save(produk);
    }

    public void deleteProduk(Long id){
        produkRepository.deleteById(id);
        
    }

}