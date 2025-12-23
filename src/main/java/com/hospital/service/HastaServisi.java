package com.hospital.service;

import com.hospital.model.Hasta;
import com.hospital.repository.HastaRepository;
import java.util.List;

public class HastaServisi {
    private final HastaRepository hastaDeposu = new HastaRepository();

    //Hasta kayıt kontrolü ve kaydetme yapar.
    public void hastaKaydet(String ad, String soyad, String tcNo) {

        if (ad.isEmpty() || soyad.isEmpty() || tcNo.length() != 11) {
            throw new IllegalArgumentException("Lütfen bilgileri eksiksiz ve TC'yi 11 hane giriniz!!!");
        }


        if (hastaDeposu.tcNoVarMi(tcNo)) {
            throw new RuntimeException("Bu TC Kimlik numarası ile kayıtlı bir hasta zaten var!!!");
        }

        Hasta yeniHasta = new Hasta(0, ad, soyad, tcNo);
        hastaDeposu.hastaKaydet(yeniHasta);
    }

    public List<Hasta> tumHastalariListele() {
        return hastaDeposu.tumHastalariGetir();
    }
}