package com.hospital.util;

import com.hospital.config.VeritabaniBaglantisi;
import java.sql.Connection;
import java.sql.Statement;

public class VeritabaniHazirlayici {
    public static void tablolariOlustur() {
        String yataklarTablosu = """
            CREATE TABLE IF NOT EXISTS yataklar (
                id INT AUTO_INCREMENT PRIMARY KEY,
                oda_no VARCHAR(50) NOT NULL,
                yatak_no VARCHAR(50) NOT NULL,
                durum ENUM('BOS', 'DOLU', 'REZERVE', 'BAKIMDA') DEFAULT 'BOS'
            ); """;

        String hastalarTablosu = """
            CREATE TABLE IF NOT EXISTS hastalar (
                id INT AUTO_INCREMENT PRIMARY KEY,
                ad VARCHAR(100) NOT NULL,
                soyad VARCHAR(100) NOT NULL,
                tc_no VARCHAR(11) UNIQUE NOT NULL
            ); """;

        String rezervasyonlarTablosu = """
            CREATE TABLE IF NOT EXISTS rezervasyonlar (
                id INT AUTO_INCREMENT PRIMARY KEY,
                yatak_id INT NOT NULL,
                hasta_id INT NOT NULL,
                giris_tarihi DATE NOT NULL,
                cikis_tarihi DATE NOT NULL,
                FOREIGN KEY (yatak_id) REFERENCES yataklar(id),
                FOREIGN KEY (hasta_id) REFERENCES hastalar(id)
            ); """;

        try (Connection baglanti = VeritabaniBaglantisi.baglantiAl();
             Statement ifade = baglanti.createStatement()) {

            ifade.execute(yataklarTablosu);
            ifade.execute(hastalarTablosu);
            ifade.execute(rezervasyonlarTablosu);
            System.out.println("Veritabanı tabloları kontrol edildi ve hazır.");

        } catch (Exception e) {
            System.err.println("Tablo oluşturma hatası: " + e.getMessage());
        }
    }
}