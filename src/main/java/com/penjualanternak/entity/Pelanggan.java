package com.penjualanternak.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

/*
 * Entity untuk tabel pelanggan
 */
@Entity
@Table(name = "pelanggan")
public class Pelanggan {

    /*
     * Primary Key
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /*
     * Nama pelanggan
     */
    @Column(nullable = false)
    private String nama;

    /*
     * Alamat pelanggan
     */
    private String alamat;

    /*
     * Nomor HP pelanggan
     */
    @Column(name = "no_hp")
    private String noHp;

    /*
     * Satu pelanggan dapat memiliki banyak transaksi penjualan
     */
    @OneToMany(mappedBy = "pelanggan")
    private List<Penjualan> daftarPenjualan;

    public Pelanggan() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getNoHp() {
        return noHp;
    }

    public void setNoHp(String noHp) {
        this.noHp = noHp;
    }

    public List<Penjualan> getDaftarPenjualan() {
        return daftarPenjualan;
    }

    public void setDaftarPenjualan(List<Penjualan> daftarPenjualan) {
        this.daftarPenjualan = daftarPenjualan;
    }
}