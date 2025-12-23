package com.hospital.controller;

import com.hospital.model.*;
import com.hospital.service.*;
import com.hospital.util.SahneYoneticisi;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.time.LocalDate;

public class RezervasyonController {
    @FXML private ComboBox<Hasta> comboHasta;
    @FXML private ComboBox<Yatak> comboYatak;
    @FXML private DatePicker dpGiris;
    @FXML private DatePicker dpCikis;

    private final HastaServisi hastaServisi = new HastaServisi();
    private final YatakServisi yatakServisi = new YatakServisi();
    private final RezervasyonServisi rezServisi = new RezervasyonServisi();

    public void initialize() {
        //hastaları yükle
        comboHasta.setItems(FXCollections.observableArrayList(hastaServisi.tumHastalariListele()));
        //bos yatakları yükle
        comboYatak.setItems(FXCollections.observableArrayList(
                yatakServisi.tumYataklariListele().stream()
                        .filter(y -> y.getDurum() == YatakDurumu.BOS)
                        .toList()
        ));

        comboHasta.setButtonCell(new ListCell<>() {
            @Override protected void updateItem(Hasta h, boolean bln) {
                super.updateItem(h, bln);
                setText(bln || h == null ? null : h.getTamAd() + " (" + h.getTcKimlikNo() + ")");
            }
        });
    }

    @FXML
    private void rezervasyonuKaydet() {
        try {
            Hasta seciliHasta = comboHasta.getValue();
            Yatak seciliYatak = comboYatak.getValue();
            LocalDate giris = dpGiris.getValue();
            LocalDate cikis = dpCikis.getValue();

            if (seciliHasta == null || seciliYatak == null || giris == null || cikis == null) {
                alertGoster("Hata", "Lütfen tüm alanları doldurunuz!!!");
                return;
            }

            Rezervasyon yeniRez = new Rezervasyon(0, seciliHasta, seciliYatak, giris, cikis);
            rezServisi.rezervasyonOlustur(yeniRez);
            alertGoster("Başarılı", "Rezervasyon başarıyla oluşturuldu. Yatak durumu güncellendi.");
            temizle();
        } catch (Exception e) {
            alertGoster("İşlem Hatası", e.getMessage());
        }
    }

    private void temizle() {
        comboHasta.setValue(null);
        comboYatak.setValue(null);
        dpGiris.setValue(null);
        dpCikis.setValue(null);
        initialize();
    }

    @FXML
    private void geriDon(ActionEvent event) {
        SahneYoneticisi.sahneDegistir(event, "/fxml/ana_panel.fxml", "Ana Panel");
    }

    private void alertGoster(String baslik, String icerik) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(baslik);
        alert.setHeaderText(null);
        alert.setContentText(icerik);
        alert.showAndWait();
    }
}