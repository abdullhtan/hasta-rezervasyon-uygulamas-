package com.hospital.repository;

import com.hospital.config.VeritabaniBaglantisi;
import com.hospital.model.Yatak;
import com.hospital.model.YatakDurumu;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class YatakRepository {

   // Yeni bir yatağı veritabanına ekler.
    public void yatakKaydet(Yatak yatak) {
        String sql = "INSERT INTO yataklar (oda_no, yatak_no, durum) VALUES (?, ?, ?)";

        try (Connection baglanti = VeritabaniBaglantisi.baglantiAl();
             PreparedStatement statement = baglanti.prepareStatement(sql)) {

            statement.setString(1, yatak.getOdaNumarasi());
            statement.setString(2, yatak.getYatakNumarasi());
            statement.setString(3, yatak.getDurum().name());
            statement.executeUpdate();
            System.out.println("Yatak başarıyla kaydedildi: " + yatak.getYatakNumarasi());

        } catch (SQLException e) {
            System.err.println("Yatak kaydedilirken hata oluştu: " + e.getMessage());
        }
    }
    public void yatakSil(int id) {
        String sql = "DELETE FROM yataklar WHERE id = ?";
        try (Connection baglanti = VeritabaniBaglantisi.baglantiAl();
             PreparedStatement ifade = baglanti.prepareStatement(sql)) {
            ifade.setInt(1, id);
            ifade.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    //  Veritabanındaki tüm yatakları liste olarak getirir.
    public List<Yatak> tumYataklariGetir() {
        List<Yatak> yatakListesi = new ArrayList<>();
        String sql = "SELECT * FROM yataklar";

        try (Connection baglanti = VeritabaniBaglantisi.baglantiAl();
             Statement statement = baglanti.createStatement();
             ResultSet sonuc = statement.executeQuery(sql)) {

            while (sonuc.next()) {
                Yatak yatak = new Yatak(
                        sonuc.getInt("id"),
                        sonuc.getString("oda_no"),
                        sonuc.getString("yatak_no"),
                        YatakDurumu.valueOf(sonuc.getString("durum"))
                );
                yatakListesi.add(yatak);
            }

        } catch (SQLException e) {
            System.err.println("Yatak listesi çekilirken hata: " + e.getMessage());
        }
        return yatakListesi;
    }


    // Belirli bir yatağın durumunu (BOS,DOLU,BAKIMDA) günceller.
    public void durumGuncelle(int yatakId, YatakDurumu yeniDurum) {
        String sql = "UPDATE yataklar SET durum = ? WHERE id = ?";

        try (Connection baglanti = VeritabaniBaglantisi.baglantiAl();
             PreparedStatement statetement = baglanti.prepareStatement(sql)) {

            statetement.setString(1, yeniDurum.name());
            statetement.setInt(2, yatakId);

            statetement.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Yatak durumu güncellenirken hata: " + e.getMessage());
        }
    }
}