package com.penjualanternak.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.penjualanternak.entity.Hewan;/*
 * Repository untuk tabel hewan
 * Digunakan untuk operasi CRUD ke database
 */
@Repository
public interface HewanRepository extends JpaRepository<Hewan, Integer> {

}