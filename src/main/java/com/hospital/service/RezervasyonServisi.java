package com.hospital.service;

import com.hospital.model.*;
import com.hospital.repository.RezervasyonRepository;
import com.hospital.repository.YatakRepository;
import java.util.List;

public class RezervasyonServisi {
    private final RezervasyonRepository rezDeposu = new RezervasyonRepository();
    private final YatakRepository yatakDeposu = new YatakRepository();

    //yeni bir rezervasyon oluşturur ve yatagın durumunu günceller
    public void rezervasyonOlustur(Rezervasyon rez) {

        if (rez.getYatak().getDurum() != YatakDurumu.BOS) {
            throw new IllegalStateException("Seçilen yatak şu an müsait değil (Durum: " + rez.getYatak().getDurum() + ")");
        }

        if (rez.getCikisTarihi().isBefore(rez.getGirisTarihi())) {
            throw new IllegalArgumentException("Çıkış tarihi, giriş tarihinden önce olamaz!!!");
        }

        rezDeposu.rezervasyonKaydet(rez);
        yatakDeposu.durumGuncelle(rez.getYatak().getId(), YatakDurumu.REZERVE);
        System.out.println("Rezervasyon işlemi ve yatak durum güncellemesi tamamlandı.");
    }


    public List<Rezervasyon> tumRezervasyonlariListele() {
        return rezDeposu.tumRezervasyonlariGetir();
    }

    //Hastayı taburcu eder ve yatağı bakıma alır.
    public void hastayiTaburcuEt(Rezervasyon rez) {

        yatakDeposu.durumGuncelle(rez.getYatak().getId(), YatakDurumu.BAKIMDA);
        System.out.println("Hasta taburcu edildi, yatak BAKIMDA moduna alındı.");
    }
}