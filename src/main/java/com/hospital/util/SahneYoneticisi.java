package com.hospital.util;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SahneYoneticisi {
    public static void sahneDegistir(ActionEvent event, String fxmlYolu, String baslik) {
        try {
            Parent kok = FXMLLoader.load(SahneYoneticisi.class.getResource(fxmlYolu));
            Stage sahne = (Stage) ((Node) event.getSource()).getScene().getWindow();
            sahne.setTitle(baslik);
            sahne.setScene(new Scene(kok));
            sahne.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}