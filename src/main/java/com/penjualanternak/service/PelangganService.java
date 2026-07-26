package com.penjualanternak.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.penjualanternak.entity.Pelanggan;
import com.penjualanternak.repository.PelangganRepository;

/*
 * Service untuk mengelola data pelanggan
 */
@Service
public class PelangganService {

    @Autowired
    private PelangganRepository pelangganRepository;

    /*
     * Menampilkan seluruh data pelanggan
     */
    public List<Pelanggan> getAllPelanggan(){
        return pelangganRepository.findAll();
    }

    /*
     * Menampilkan pelanggan berdasarkan ID
     */
    public Optional<Pelanggan> getPelangganById(Integer id){
        return pelangganRepository.findById(id);
    }

    /*
     * Menyimpan data pelanggan
     */
    public Pelanggan savePelanggan(Pelanggan pelanggan){
        return pelangganRepository.save(pelanggan);
    }

    /*
     * Menghapus data pelanggan
     */
    public void deletePelanggan(Integer id){
        pelangganRepository.deleteById(id);
    }

}