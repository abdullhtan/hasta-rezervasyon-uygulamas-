package com.hospital.model;

public class Yatak {
    private int id;
    private String odaNumarasi;
    private String yatakNumarasi;
    private YatakDurumu durum;


    public Yatak(int id, String odaNumarasi, String yatakNumarasi, YatakDurumu durum) {
        this.id = id;
        this.odaNumarasi = odaNumarasi;
        this.yatakNumarasi = yatakNumarasi;
        this.durum = durum;
    }


    public int getId() { return id; }
    public String getOdaNumarasi() { return odaNumarasi; }
    public String getYatakNumarasi() { return yatakNumarasi; }
    public YatakDurumu getDurum() { return durum; }
    public void setDurum(YatakDurumu durum) { this.durum = durum; }

    @Override
    public String toString() {
        return "Oda: " + odaNumarasi + " - Yatak: " + yatakNumarasi;
    }
}