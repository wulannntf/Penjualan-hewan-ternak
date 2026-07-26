package com.penjualanternak.controller;

import com.penjualanternak.entity.DetailPenjualan;
import com.penjualanternak.service.DetailPenjualanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/*
 * REST Controller untuk mengelola data detail penjualan
 */
@RestController
@RequestMapping("/api/detail-penjualan")
public class DetailPenjualanController {

    @Autowired
    private DetailPenjualanService detailPenjualanService;

    /*
     * Menampilkan seluruh data detail penjualan
     */
    @GetMapping
    public List<DetailPenjualan> getAllDetailPenjualan() {
        return detailPenjualanService.getAllDetailPenjualan();
    }

    /*
     * Menampilkan detail penjualan berdasarkan ID
     */
    @GetMapping("/{id}")
    public DetailPenjualan getDetailPenjualanById(@PathVariable Integer id) {
        return detailPenjualanService.getDetailPenjualanById(id).orElse(null);
    }

    /*
     * Menambah data detail penjualan
     */
    @PostMapping
    public DetailPenjualan saveDetailPenjualan(@RequestBody DetailPenjualan detailPenjualan) {
        return detailPenjualanService.saveDetailPenjualan(detailPenjualan);
    }

    /*
     * Mengubah data detail penjualan
     */
    @PutMapping("/{id}")
    public DetailPenjualan updateDetailPenjualan(@PathVariable Integer id,
                                                 @RequestBody DetailPenjualan detailPenjualan) {
        detailPenjualan.setId(id);
        return detailPenjualanService.saveDetailPenjualan(detailPenjualan);
    }

    /*
     * Menghapus data detail penjualan
     */
    @DeleteMapping("/{id}")
    public void deleteDetailPenjualan(@PathVariable Integer id) {
        detailPenjualanService.deleteDetailPenjualan(id);
    }

}