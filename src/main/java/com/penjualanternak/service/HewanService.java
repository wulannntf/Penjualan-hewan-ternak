package com.penjualanternak.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.penjualanternak.entity.Hewan;
import com.penjualanternak.repository.HewanRepository;

/*
 * Service untuk mengelola data hewan
 */
@Service
public class HewanService {

    @Autowired
    private HewanRepository hewanRepository;

    /*
     * Menampilkan seluruh data hewan
     */
    public List<Hewan> getAllHewan(){
        return hewanRepository.findAll();
    }

    /*
     * Menampilkan data hewan berdasarkan ID
     */
    public Optional<Hewan> getHewanById(Integer id){
        return hewanRepository.findById(id);
    }

    /*
     * Menyimpan data hewan
     */
    public Hewan saveHewan(Hewan hewan){
        return hewanRepository.save(hewan);
    }

    /*
     * Menghapus data hewan
     */
    public void deleteHewan(Integer id){
        hewanRepository.deleteById(id);
    }

    //mengurutkan data hewan

    public List<Hewan> getAllHewan(String sort){
    
    Sort sorting = Sort.by("id").ascending();

    switch (sort == null ? "" : sort) {

        case "namaHewanAsc":
            sorting = Sort.by("namaHewan").ascending();
            break;

        case "namaDesc":
            sorting = Sort.by("namaHewan").descending();
            break;

        case "hargaAsc":
            sorting = Sort.by("harga").ascending();
            break;

        case "hargaDesc":
            sorting = Sort.by("harga").descending();
            break;

        case "stokAsc":
            sorting = Sort.by("stok").ascending();
            break;

        case "stokDesc":
            sorting = Sort.by("stok").descending();
            break;

        default:
            sorting = Sort.by("id").ascending();
    }

    return hewanRepository.findAll(sorting);
}

}