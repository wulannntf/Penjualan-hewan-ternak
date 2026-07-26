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

import com.penjualanternak.entity.Hewan;
import com.penjualanternak.service.HewanService;

@Controller
@RequestMapping("/hewan")
public class HewanController {

    @Autowired
    private HewanService hewanService;

    /*
     * Menampilkan seluruh data hewan
     */
    @GetMapping
public String index(
        @RequestParam(required = false) String sort,
        Model model){

    model.addAttribute(
            "listHewan",
            hewanService.getAllHewan(sort));

    model.addAttribute("sort", sort);

    return "hewan";
}

    /*
     * Menampilkan form tambah hewan
     */
    @GetMapping("/tambah")
    public String tambah(Model model){

        model.addAttribute("hewan", new Hewan());

        return "form-hewan";
    }

    /*
     * Menyimpan data hewan
     */
    @PostMapping("/simpan")
    public String simpan(@ModelAttribute Hewan hewan){

        hewanService.saveHewan(hewan);

        return "redirect:/hewan";
    }

    /*
     * Menampilkan form edit
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id,
                       Model model){

        Hewan hewan =
                hewanService.getHewanById(id).orElse(null);

        model.addAttribute("hewan", hewan);

        return "form-hewan";
    }

    /*
     * Menghapus data hewan
     */
    @GetMapping("/hapus/{id}")
    public String hapus(@PathVariable Integer id){

        hewanService.deleteHewan(id);

        return "redirect:/hewan";
    }

}