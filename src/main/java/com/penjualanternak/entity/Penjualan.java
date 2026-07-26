package com.penjualanternak.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/*
 * Entity untuk tabel penjualan
 */
@Entity
@Table(name = "penjualan")
public class Penjualan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private LocalDate tanggal;

    private BigDecimal totalHarga;

    /*
     * Banyak transaksi dimiliki satu pelanggan
     */
    @ManyToOne
    @JoinColumn(name = "pelanggan_id")
    private Pelanggan pelanggan;

    /*
     * Satu transaksi memiliki banyak detail
     */
    @OneToMany(mappedBy = "penjualan")
    private List<DetailPenjualan> detailPenjualan;

    public Penjualan() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDate getTanggal() {
        return tanggal;
    }

    public void setTanggal(LocalDate tanggal) {
        this.tanggal = tanggal;
    }

    public BigDecimal getTotalHarga() {
        return totalHarga;
    }

    public void setTotalHarga(BigDecimal totalHarga) {
        this.totalHarga = totalHarga;
    }

    public Pelanggan getPelanggan() {
        return pelanggan;
    }

    public void setPelanggan(Pelanggan pelanggan) {
        this.pelanggan = pelanggan;
    }

    public List<DetailPenjualan> getDetailPenjualan() {
        return detailPenjualan;
    }

    public void setDetailPenjualan(List<DetailPenjualan> detailPenjualan) {
        this.detailPenjualan = detailPenjualan;
    }
}