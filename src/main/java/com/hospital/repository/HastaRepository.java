package com.hospital.repository;

import com.hospital.config.VeritabaniBaglantisi;
import com.hospital.model.Hasta;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HastaRepository {

    //Yeni hastayı veritabanına kaydeder
    public void hastaKaydet(Hasta hasta) {
        String sql = "INSERT INTO hastalar (ad, soyad, tc_no) VALUES (?, ?, ?)";

        try (Connection baglanti = VeritabaniBaglantisi.baglantiAl();
             PreparedStatement statement = baglanti.prepareStatement(sql)) {

            statement.setString(1, hasta.getAd());
            statement.setString(2, hasta.getSoyad());
            statement.setString(3, hasta.getTcKimlikNo());

            statement.executeUpdate();
            System.out.println("Hasta başarıyla kaydedildi: " + hasta.getTamAd());

        } catch (SQLException e) {
            System.err.println("Hasta kaydedilirken hata: " + e.getMessage());
        }
    }

    // Veritabanında aynı tc kimlik no varmı diye kontrol eder.
    public boolean tcNoVarMi(String tcNo) {
        String sql = "SELECT 1 FROM hastalar WHERE tc_no = ?";

        try (Connection baglanti = VeritabaniBaglantisi.baglantiAl();
             PreparedStatement statement = baglanti.prepareStatement(sql)) {

            statement.setString(1, tcNo);
            ResultSet sonuc = statement.executeQuery();
            return sonuc.next();

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    //Tüm hasta listesini veritabanından çeker.
    public List<Hasta> tumHastalariGetir() {
        List<Hasta> hastaListesi = new ArrayList<>();
        String sql = "SELECT * FROM hastalar";

        try (Connection baglanti = VeritabaniBaglantisi.baglantiAl();
             Statement statement = baglanti.createStatement();
             ResultSet sonuc = statement.executeQuery(sql)) {

            while (sonuc.next()) {
                Hasta hasta = new Hasta(
                        sonuc.getInt("id"),
                        sonuc.getString("ad"),
                        sonuc.getString("soyad"),
                        sonuc.getString("tc_no")
                );
                hastaListesi.add(hasta);
            }

        } catch (SQLException e) {
            System.err.println("Hasta listesi çekilirken hata: " + e.getMessage());
        }
        return hastaListesi;
    }
}