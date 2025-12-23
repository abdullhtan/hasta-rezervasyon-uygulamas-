package com.hospital.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Mysql veritabanı bağlantı yönetimini sağlayan sınıf

public class VeritabaniBaglantisi {

    // MySQL bağlantı bilgilerini buraya giriyoruz
    private static final String URL = "jdbc:mysql://localhost:3306/hastane_otomasyon_db";
    private static final String KULLANICI = "root";
    private static final String SIFRE = "";

    //Myql  sunucusuna yeni bir bağlantı açar.


    public static Connection baglantiAl() throws SQLException {
        try {
            //mysql sürücüsünü yüklüyoruz
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, KULLANICI, SIFRE);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Veritabanı Sürücüsü bulunamadı: " + e.getMessage());
        }
    }
}