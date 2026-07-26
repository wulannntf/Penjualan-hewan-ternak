package com.penjualanternak.entity;

import java.math.BigDecimal;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

/*
 * Entity untuk tabel hewan
 */
@Entity
@Table(name = "hewan")
public class Hewan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nama_hewan", nullable = false)
    private String namaHewan;

    @Column(nullable = false)
    private String jenis;
    private String ras;
    private Integer umur;
    private BigDecimal berat;
    private BigDecimal harga;
    private Integer stok;

    /*
     * Satu hewan dapat muncul di banyak detail penjualan
     */
    @OneToMany(mappedBy = "hewan")
    private List<DetailPenjualan> detailPenjualan;

    public Hewan() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNamaHewan() {
        return namaHewan;
    }

    public void setNamaHewan(String namaHewan) {
        this.namaHewan = namaHewan;
    }

    public String getJenis() {
        return jenis;
    }

    public void setJenis(String jenis) {
        this.jenis = jenis;
    }

    public String getRas() {
        return ras;
    }

    public void setRas(String ras) {
        this.ras = ras;
    }

    public Integer getUmur() {
        return umur;
    }

    public void setUmur(Integer umur) {
        this.umur = umur;
    }

    public BigDecimal getBerat() {
        return berat;
    }

    public void setBerat(BigDecimal berat) {
        this.berat = berat;
    }

    public BigDecimal getHarga() {
        return harga;
    }

    public void setHarga(BigDecimal harga) {
        this.harga = harga;
    }

    public Integer getStok() {
        return stok;
    }

    public void setStok(Integer stok) {
        this.stok = stok;
    }

    public List<DetailPenjualan> getDetailPenjualan() {
        return detailPenjualan;
    }

    public void setDetailPenjualan(List<DetailPenjualan> detailPenjualan) {
        this.detailPenjualan = detailPenjualan;
    }
}