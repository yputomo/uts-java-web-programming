package com.example.Latihan3;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class TestController {

    @GetMapping("/")
    @ResponseBody
    public String index() {
        return """
               Biodata Mahasiswa<br>
               Nama : Yoga<br>
               NIM  : 2312510130<br>
               Mata Kuliah : Java Web Programming<br>
               Prodi: Sistem Informasi<br>
               """;
    }
}
