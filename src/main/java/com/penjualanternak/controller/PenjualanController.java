package com.penjualanternak.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.penjualanternak.entity.Penjualan;
import com.penjualanternak.service.HewanService;
import com.penjualanternak.service.PelangganService;
import com.penjualanternak.service.PenjualanService;

@Controller
@RequestMapping("/penjualan")
public class PenjualanController {

    @Autowired
    private PenjualanService penjualanService;

    @Autowired
    private PelangganService pelangganService;

    @Autowired
private HewanService hewanService;

    /*
     * Menampilkan seluruh data penjualan
     */
    @GetMapping
    public String index(Model model){

        model.addAttribute("listPenjualan",
                penjualanService.getAllPenjualan());

        return "penjualan";
    }

    /*
     * Menampilkan form tambah penjualan
     */
    @GetMapping("/tambah")
public String tambah(Model model){

    model.addAttribute("penjualan",
            new Penjualan());

    model.addAttribute("listPelanggan",
            pelangganService.getAllPelanggan());

    model.addAttribute("listHewan",
            hewanService.getAllHewan());

    return "form-penjualan";

}

    /*
     * Menyimpan data penjualan
     */
  @PostMapping("/simpan")
public String simpan(@ModelAttribute("penjualan") Penjualan penjualan,
                     @RequestParam Integer hewanId,
                     @RequestParam Integer jumlah,
                     Model model){

    boolean berhasil = penjualanService.simpanPenjualan(
            penjualan,
            hewanId,
            jumlah);

    if(!berhasil){

        model.addAttribute(
                "error",
                "Stok hewan tidak mencukupi.");

        model.addAttribute(
                "listPelanggan",
                pelangganService.getAllPelanggan());

        model.addAttribute(
                "listHewan",
                hewanService.getAllHewan());

        model.addAttribute(
                "hewanId",
                hewanId);

        model.addAttribute(
                "jumlah",
                jumlah);
 
        model.addAttribute("tanggal", penjualan.getTanggal());
        
        return "form-penjualan";

    }

    return "redirect:/penjualan";

}

    /*
     * Menghapus transaksi
     */
    @GetMapping("/hapus/{id}")
    public String hapus(@PathVariable Integer id){

        penjualanService.deletePenjualan(id);

        return "redirect:/penjualan";
    }

}