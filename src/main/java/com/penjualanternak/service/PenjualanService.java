package com.penjualanternak.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.penjualanternak.entity.DetailPenjualan;
import com.penjualanternak.entity.Hewan;
import com.penjualanternak.entity.Penjualan;
import com.penjualanternak.repository.DetailPenjualanRepository;
import com.penjualanternak.repository.HewanRepository;
import com.penjualanternak.repository.PenjualanRepository;

/*
 * Service untuk mengelola transaksi penjualan
 */
    @Service
    public class PenjualanService {

    @Autowired
    private PenjualanRepository penjualanRepository;

    @Autowired
    private HewanRepository hewanRepository;

    @Autowired
    private DetailPenjualanRepository detailRepository;

    /*
     * Menampilkan seluruh transaksi
     */
    public List<Penjualan> getAllPenjualan() {
        return penjualanRepository.findAll();
    }

    /*
     * Mencari transaksi berdasarkan ID
     */
    public Optional<Penjualan> getPenjualanById(Integer id) {
        return penjualanRepository.findById(id);
    }

   /*
 * Menyimpan transaksi sekaligus mengurangi stok
 */
public boolean simpanPenjualan(Penjualan penjualan,
                               Integer hewanId,
                               Integer jumlah){

    Hewan hewan = hewanRepository.findById(hewanId).orElse(null);

    if(hewan == null){
        return false;
    }

    /*
     * Validasi stok
     */
    if(jumlah > hewan.getStok()){

        return false;

    }

    BigDecimal subtotal =
            hewan.getHarga().multiply(BigDecimal.valueOf(jumlah));

    penjualan.setTotalHarga(subtotal);

    Penjualan simpan =
            penjualanRepository.save(penjualan);

    DetailPenjualan detail =
            new DetailPenjualan();

    detail.setPenjualan(simpan);

    detail.setHewan(hewan);

    detail.setJumlah(jumlah);

    detail.setHarga(hewan.getHarga());

    detail.setSubtotal(subtotal);

    detailRepository.save(detail);

    /*
     * Mengurangi stok
     */
    hewan.setStok(hewan.getStok() - jumlah);

    hewanRepository.save(hewan);

    return true;

}

    /*
     * Menghapus transaksi
     */
    public void deletePenjualan(Integer id){
        penjualanRepository.deleteById(id);
    }

    /*
 * Menghitung total pendapatan
 */
public BigDecimal getTotalPendapatan(){

    return penjualanRepository.getTotalPendapatan();

}

}