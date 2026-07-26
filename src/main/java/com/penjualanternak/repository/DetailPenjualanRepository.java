package com.penjualanternak.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.penjualanternak.entity.DetailPenjualan;

public interface DetailPenjualanRepository extends JpaRepository<DetailPenjualan, Integer> {

    @Query(value = """
        SELECT MONTH(p.tanggal), SUM(d.jumlah)
        FROM detail_penjualan d
        JOIN penjualan p ON d.penjualan_id = p.id
        GROUP BY MONTH(p.tanggal)
        ORDER BY MONTH(p.tanggal)
        """, nativeQuery = true)
    List<Object[]> grafikHewanTerjual();

}