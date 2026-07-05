package com.example.pengingat_obat1;

import java.io.Serializable;

public class Obat implements Serializable {
    private String namaPasien;
    private String namaObat;
    private String dosis;
    private String waktu;

    public Obat(String namaPasien, String namaObat, String dosis, String waktu) {
        this.namaPasien = namaPasien;
        this.namaObat = namaObat;
        this.dosis = dosis;
        this.waktu = waktu;
    }

    public String getNamaPasien() { return namaPasien; }
    public String getNamaObat() { return namaObat; }
    public String getDosis() { return dosis; }
    public String getWaktu() { return waktu; }
}