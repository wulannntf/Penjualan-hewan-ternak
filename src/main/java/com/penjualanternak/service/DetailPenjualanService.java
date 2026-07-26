package com.penjualanternak.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.penjualanternak.entity.DetailPenjualan;
import com.penjualanternak.repository.DetailPenjualanRepository;

/*
 * Service untuk mengelola data detail penjualan
 */
@Service
public class DetailPenjualanService {

    @Autowired
    private DetailPenjualanRepository detailPenjualanRepository;

    /*
     * Menampilkan seluruh data detail penjualan
     */
    public List<DetailPenjualan> getAllDetailPenjualan(){
        return detailPenjualanRepository.findAll();
    }

    /*
     * Menampilkan detail penjualan berdasarkan ID
     */
    public Optional<DetailPenjualan> getDetailPenjualanById(Integer id){
        return detailPenjualanRepository.findById(id);
    }

    /*
     * Menyimpan data detail penjualan
     */
    public DetailPenjualan saveDetailPenjualan(DetailPenjualan detailPenjualan){
        return detailPenjualanRepository.save(detailPenjualan);
    }

    /*
     * Menghapus data detail penjualan
     */
    public void deleteDetailPenjualan(Integer id){
        detailPenjualanRepository.deleteById(id);
    }

}