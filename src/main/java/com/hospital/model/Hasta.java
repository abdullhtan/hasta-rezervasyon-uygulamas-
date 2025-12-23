package com.hospital.model;

public class Hasta {
    private int id;
    private String ad;
    private String soyad;
    private String tcKimlikNo;

    public Hasta(int id, String ad, String soyad, String tcKimlikNo) {
        this.id = id;
        this.ad = ad;
        this.soyad = soyad;
        this.tcKimlikNo = tcKimlikNo;
    }

    public int getId() { return id; }
    public String getAd() { return ad; }
    public String getSoyad() { return soyad; }
    public String getTcKimlikNo() { return tcKimlikNo; }

    public String getTamAd() {
        return ad+ " " +soyad;
    }

    @Override
    public String toString() {
        return getTamAd() + " TC: " + tcKimlikNo;
    }
}