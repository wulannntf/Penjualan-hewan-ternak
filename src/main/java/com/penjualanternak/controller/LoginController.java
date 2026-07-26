package com.penjualanternak.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.penjualanternak.repository.DetailPenjualanRepository;
import com.penjualanternak.repository.PenjualanRepository;
import com.penjualanternak.service.HewanService;
import com.penjualanternak.service.PelangganService;
import com.penjualanternak.service.PenjualanService;

@Controller
public class LoginController {

    @Autowired
    private PelangganService pelangganService;

    @Autowired
    private HewanService hewanService;

    @Autowired
    private PenjualanService penjualanService;

    @Autowired
private PenjualanRepository penjualanRepository;

@Autowired
private DetailPenjualanRepository detailPenjualanRepository;

    /*
     * Menampilkan halaman login
     */
    @GetMapping("/")
    public String loginPage() {
        return "login";
    }

    /*
     * Proses Login Admin
     */
    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        Model model) {

        if(username.equals("wulan") && password.equals("wulan123")){

            return "redirect:/dashboard";

        }

        model.addAttribute("error",
                "Username atau Password salah!");

        return "login";

    }

    /*
 * Dashboard
 */
@GetMapping("/dashboard")
public String dashboard(Model model){

    model.addAttribute(
            "totalPelanggan",
            pelangganService.getAllPelanggan().size());

    model.addAttribute(
            "totalHewan",
            hewanService.getAllHewan().size());

    model.addAttribute(
            "totalPenjualan",
            penjualanService.getAllPenjualan().size());

    model.addAttribute(
            "totalPendapatan",
            penjualanService.getTotalPendapatan());

   List<Object[]> dataPendapatan =
        penjualanRepository.grafikPendapatan();

List<Object[]> dataHewan =
        detailPenjualanRepository.grafikHewanTerjual();

List<String> bulan = new ArrayList<>();

List<Double> jumlahPendapatan = new ArrayList<>();

List<Integer> jumlahHewan = new ArrayList<>();

String[] namaBulan={
        "",
        "Jan",
        "Feb",
        "Mar",
        "Apr",
        "Mei",
        "Jun",
        "Jul",
        "Agu",
        "Sep",
        "Okt",
        "Nov",
        "Des"
};

for(int i=0;i<dataPendapatan.size();i++){

    Integer no=((Number)dataPendapatan.get(i)[0]).intValue();

    bulan.add(namaBulan[no]);

    jumlahPendapatan.add(
            ((Number)dataPendapatan.get(i)[1]).doubleValue()
    );

}

for(Object[] row:dataHewan){

    jumlahHewan.add(
            ((Number)row[1]).intValue()
    );

}

model.addAttribute("bulan",bulan);

model.addAttribute("jumlahPendapatan",jumlahPendapatan);

model.addAttribute("jumlahHewan",jumlahHewan);   

    return "dashboard";

}
   

}

