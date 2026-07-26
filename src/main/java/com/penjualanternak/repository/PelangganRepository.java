package com.penjualanternak.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.penjualanternak.entity.Pelanggan;

/*
 * Repository untuk tabel pelanggan
 * Digunakan untuk operasi CRUD ke database
 */
@Repository
public interface PelangganRepository extends JpaRepository<Pelanggan, Integer> {
    
}