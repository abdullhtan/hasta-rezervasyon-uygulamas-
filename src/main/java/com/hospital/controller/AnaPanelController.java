package com.hospital.controller;

import com.hospital.model.Yatak;
import com.hospital.model.YatakDurumu;
import com.hospital.service.YatakServisi;
import com.hospital.util.SahneYoneticisi;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.Optional;

public class AnaPanelController {
    @FXML private TableView<Yatak> yatakTablosu;
    @FXML private TableColumn<Yatak, String> sutunOda, sutunYatak;
    @FXML private TableColumn<Yatak, YatakDurumu> sutunDurum;
    @FXML private TextField txtOdaNo, txtYatakNo;
    @FXML private ComboBox<YatakDurumu> comboDurum;

    private final YatakServisi yatakServisi = new YatakServisi();

    public void initialize() {
        sutunOda.setCellValueFactory(new PropertyValueFactory<>("odaNumarasi"));
        sutunYatak.setCellValueFactory(new PropertyValueFactory<>("yatakNumarasi"));
        sutunDurum.setCellValueFactory(new PropertyValueFactory<>("durum"));

        comboDurum.setItems(FXCollections.observableArrayList(YatakDurumu.values()));

        verileriYukle();
    }

    private void verileriYukle() {
        yatakTablosu.setItems(FXCollections.observableArrayList(yatakServisi.tumYataklariListele()));
    }

    @FXML
    private void yatakEkle() {
        try {
            if (txtOdaNo.getText().isEmpty() || txtYatakNo.getText().isEmpty()) {
                uyariGoster(Alert.AlertType.WARNING, "Uyarı", "Lütfen tüm alanları doldurun.");
                return;
            }
            yatakServisi.yeniYatakEkle(txtOdaNo.getText(), txtYatakNo.getText());
            txtOdaNo.clear();
            txtYatakNo.clear();
            verileriYukle();
        } catch (Exception e) {
            uyariGoster(Alert.AlertType.ERROR, "Hata", e.getMessage());
        }
    }

    @FXML
    private void yatakSil() {
        Yatak secili = yatakTablosu.getSelectionModel().getSelectedItem();
        if (secili != null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Silme Onayı");
            alert.setHeaderText(null);
            alert.setContentText(secili.getOdaNumarasi() + " No'lu odayı silmek istediğinize emin misiniz?");

            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                yatakServisi.yatakSil(secili.getId());
                verileriYukle();
            }
        } else {
            uyariGoster(Alert.AlertType.WARNING, "Seçim Yapılmadı", "Lütfen silinecek yatağı tablodan seçin.");
        }
    }

    @FXML
    private void durumDegistir() {
        Yatak secili = yatakTablosu.getSelectionModel().getSelectedItem();
        YatakDurumu yeniDurum = comboDurum.getValue();

        if (secili != null && yeniDurum != null) {
            yatakServisi.yatakDurumunuGuncelle(secili.getId(), yeniDurum);
            verileriYukle();
            uyariGoster(Alert.AlertType.INFORMATION, "Başarılı", "Yatak durumu güncellendi.");
        } else {
            uyariGoster(Alert.AlertType.WARNING, "Eksik Seçim", "Lütfen yatak ve yeni durumu seçin.");
        }
    }

    @FXML
    private void hastalariGoster(ActionEvent event) {
        SahneYoneticisi.sahneDegistir(event, "/fxml/hasta_kayit.fxml", "Hasta Kayıt Yönetimi");
    }

    @FXML
    private void rezervasyonGoster(ActionEvent event) {
        SahneYoneticisi.sahneDegistir(event, "/fxml/rezervasyon.fxml", "Rezervasyon Oluştur");
    }

    private void uyariGoster(Alert.AlertType tip, String baslik, String icerik) {
        Alert alert = new Alert(tip);
        alert.setTitle(baslik);
        alert.setHeaderText(null);
        alert.setContentText(icerik);
        alert.showAndWait();
    }
}