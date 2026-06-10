/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.Latihan2;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    // Endpoint utama (root)
    @GetMapping("/")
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
