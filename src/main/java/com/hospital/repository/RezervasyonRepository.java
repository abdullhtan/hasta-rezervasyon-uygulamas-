package com.hospital.repository;

import com.hospital.config.VeritabaniBaglantisi;
import com.hospital.model.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RezervasyonRepository {

    //Yeni bir rezervasyonu veritabanına ekler.
    public void rezervasyonKaydet(Rezervasyon rezervasyon) {
        String sql = "INSERT INTO rezervasyonlar (yatak_id, hasta_id, giris_tarihi, cikis_tarihi) VALUES (?, ?, ?, ?)";

        try (Connection baglanti = VeritabaniBaglantisi.baglantiAl();
             PreparedStatement statement = baglanti.prepareStatement(sql)) {

            statement.setInt(1, rezervasyon.getYatak().getId());
            statement.setInt(2, rezervasyon.getHasta().getId());
            statement.setDate(3, java.sql.Date.valueOf(rezervasyon.getGirisTarihi()));
            statement.setDate(4, java.sql.Date.valueOf(rezervasyon.getCikisTarihi()));

            statement.executeUpdate();
            System.out.println("Rezervasyon başarıyla oluşturuldu.");

        } catch (SQLException e) {
            System.err.println("Rezervasyon kaydedilirken hata: " + e.getMessage());
        }
    }

    //Üç tabloyu birleştirerek tüm rezervasyon detaylarını getirir.
    public List<Rezervasyon> tumRezervasyonlariGetir() {
        List<Rezervasyon> liste = new ArrayList<>();
        String sql = """
            SELECT r.*, 
                   h.ad, h.soyad, h.tc_no, 
                   y.oda_no, y.yatak_no, y.durum 
            FROM rezervasyonlar r
            INNER JOIN hastalar h ON r.hasta_id = h.id
            INNER JOIN yataklar y ON r.yatak_id = y.id
            """;

        try (Connection baglanti = VeritabaniBaglantisi.baglantiAl();
             Statement statement = baglanti.createStatement();
             ResultSet sonuc = statement.executeQuery(sql)) {

            while (sonuc.next()) {

                Hasta hasta = new Hasta(
                        sonuc.getInt("hasta_id"),
                        sonuc.getString("ad"),
                        sonuc.getString("soyad"),
                        sonuc.getString("tc_no")
                );

                Yatak yatak = new Yatak(
                        sonuc.getInt("yatak_id"),
                        sonuc.getString("oda_no"),
                        sonuc.getString("yatak_no"),
                        YatakDurumu.valueOf(sonuc.getString("durum"))
                );

                Rezervasyon rez = new Rezervasyon(
                        sonuc.getInt("id"),
                        hasta,
                        yatak,
                        sonuc.getDate("giris_tarihi").toLocalDate(),
                        sonuc.getDate("cikis_tarihi").toLocalDate()
                );
                liste.add(rez);
            }
        } catch (SQLException e) {
            System.err.println("Rezervasyonlar listelenirken hata: " + e.getMessage());
        }
        return liste;
    }
}