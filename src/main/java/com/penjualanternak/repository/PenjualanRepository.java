package com.penjualanternak.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.penjualanternak.entity.Penjualan;

/*
 * Repository untuk mengelola data Penjualan
 */
@Repository
public interface PenjualanRepository extends JpaRepository<Penjualan, Integer> {

    /*
     * Menghitung total seluruh pendapatan
     */
    @Query("SELECT COALESCE(SUM(p.totalHarga),0) FROM Penjualan p")
    BigDecimal getTotalPendapatan();

    // Total penjualan setiap bulan
    @Query(value = """
SELECT MONTH(tanggal) AS bulan,
COUNT(*) AS total
FROM penjualan
GROUP BY MONTH(tanggal)
ORDER BY MONTH(tanggal)
""", nativeQuery = true)
    List<Object[]> grafikPenjualan();

// Total pendapatan setiap bulan
    @Query(value = """
SELECT MONTH(tanggal) AS bulan,
SUM(total_harga) AS total
FROM penjualan
GROUP BY MONTH(tanggal)
ORDER BY MONTH(tanggal)
""", nativeQuery = true)
    List<Object[]> grafikPendapatan();

    //Jumlah hewan terjual setiap bulan
    @Query(value = """
            SELECT
                MONTH(p.tanggal),
                SUM(d.jumlah)
            FROM detail_penjualan d
            JOIN penjualan p
                ON d.penjualan_id=p.id
            GROUP BY MONTH(p.tanggal)
            ORDER BY MONTH(p.tanggal)
            """, nativeQuery = true)
    List<Object[]> grafikHewanTerjual();

}
