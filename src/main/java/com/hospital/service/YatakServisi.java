package com.hospital.service;

import com.hospital.model.Yatak;
import com.hospital.model.YatakDurumu;
import com.hospital.repository.YatakRepository;
import java.util.List;

public class YatakServisi {
    private final YatakRepository yatakDeposu = new YatakRepository();

    // Yeni yatak ekler
    public void yeniYatakEkle(String odaNo, String yatakNo) {

        if (odaNo == null || odaNo.trim().isEmpty() || yatakNo == null || yatakNo.trim().isEmpty()) {
            throw new IllegalArgumentException("Oda ve yatak numarası boş bırakılamaz!");
        }

        Yatak yeniYatak = new Yatak(0, odaNo, yatakNo, YatakDurumu.BOS);
        yatakDeposu.yatakKaydet(yeniYatak);
    }

    public List<Yatak> tumYataklariListele() {
        return yatakDeposu.tumYataklariGetir();
    }

    public void yatakSil(int id) {
        yatakDeposu.yatakSil(id);
    }

    public void yatakDurumunuGuncelle(int id, YatakDurumu durum) {
        yatakDeposu.durumGuncelle(id, durum);
    }
}