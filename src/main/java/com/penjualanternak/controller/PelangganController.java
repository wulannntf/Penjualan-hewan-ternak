package com.penjualanternak.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.penjualanternak.entity.Pelanggan;
import com.penjualanternak.service.PelangganService;

@Controller
@RequestMapping("/pelanggan")
public class PelangganController {

    @Autowired
    private PelangganService pelangganService;

    /*
     * Menampilkan seluruh data pelanggan
     */
    @GetMapping
    public String index(Model model){

        model.addAttribute("listPelanggan",
                pelangganService.getAllPelanggan());

        return "pelanggan";
    }

    /*
     * Menampilkan form tambah pelanggan
     */
    @GetMapping("/tambah")
    public String tambah(Model model){

        model.addAttribute("pelanggan", new Pelanggan());

        return "form-pelanggan";
    }

    /*
     * Menyimpan data pelanggan
     */
    @PostMapping("/simpan")
    public String simpan(@ModelAttribute Pelanggan pelanggan){

        pelangganService.savePelanggan(pelanggan);

        return "redirect:/pelanggan";
    }

    /*
     * Menampilkan form edit pelanggan
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id,
                       Model model){

        Pelanggan pelanggan =
                pelangganService.getPelangganById(id).orElse(null);

        model.addAttribute("pelanggan", pelanggan);

        return "form-pelanggan";
    }

    /*
     * Menghapus data pelanggan
     */
    @GetMapping("/hapus/{id}")
    public String hapus(@PathVariable Integer id){

        pelangganService.deletePelanggan(id);

        return "redirect:/pelanggan";
    }

}