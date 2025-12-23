package com.hospital.controller;

import com.hospital.model.Hasta;
import com.hospital.service.HastaServisi;
import com.hospital.util.SahneYoneticisi;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class HastaKayitController {
    @FXML private TextField txtAd, txtSoyad, txtTcNo;
    @FXML private TableView<Hasta> hastaTablosu;
    @FXML private TableColumn<Hasta, String> sutunAd, sutunSoyad, sutunTc;

    private final HastaServisi hastaServisi = new HastaServisi();

    public void initialize() {
        sutunAd.setCellValueFactory(new PropertyValueFactory<>("ad"));
        sutunSoyad.setCellValueFactory(new PropertyValueFactory<>("soyad"));
        sutunTc.setCellValueFactory(new PropertyValueFactory<>("tcKimlikNo"));

        tabloyuGuncelle();
    }

    @FXML
    private void hastaKaydet() {
        try {
            hastaServisi.hastaKaydet(txtAd.getText(), txtSoyad.getText(), txtTcNo.getText());
            txtAd.clear(); txtSoyad.clear(); txtTcNo.clear();
            tabloyuGuncelle();
            alertGoster(Alert.AlertType.INFORMATION, "Başarılı", "Hasta başarıyla kaydedildi.");
        } catch (Exception e) {
            alertGoster(Alert.AlertType.ERROR, "Hata", e.getMessage());
        }
    }

    private void tabloyuGuncelle() {
        hastaTablosu.setItems(FXCollections.observableArrayList(hastaServisi.tumHastalariListele()));
    }

    @FXML
    private void geriDon(ActionEvent event) {
        SahneYoneticisi.sahneDegistir(event, "/fxml/ana_panel.fxml", "Ana Panel");
    }

    private void alertGoster(Alert.AlertType tip, String baslik, String icerik) {
        Alert alert = new Alert(tip);
        alert.setTitle(baslik);
        alert.setHeaderText(null);
        alert.setContentText(icerik);
        alert.showAndWait();
    }
}