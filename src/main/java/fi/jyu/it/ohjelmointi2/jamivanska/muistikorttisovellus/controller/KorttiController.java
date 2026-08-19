package fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.controller;

import fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.App;
import fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.model.Kortti;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class KorttiController implements Initializable {
    @FXML
    private Label kortinKasite;
    @FXML
    private Label kortinSelite;
    @FXML
    private Button muokkaaKorttiaPainike;
    @FXML
    private Button poistaKorttiPainike;
    private Runnable onPoisto;
    private Runnable onMuokkaus;
    private Kortti kortti;

    public void initialize(URL url, ResourceBundle resourceBundle) {
        muokkaaKorttiaPainike.setOnAction(_ -> muokkaaKorttia());
        poistaKorttiPainike.setOnAction(_ -> poistaKortti());
    }

    public void naytaKortti(Kortti kortti) {
        this.kortti = kortti;
        kortinKasite.setText(kortti.getKasite());
        kortinSelite.setText(kortti.getSelite());
    }

    public void setOnPoisto(Runnable callback) {
        this.onPoisto = callback;
    }

    public void setOnMuokkaus(Runnable callback) {
        onMuokkaus = callback;
    }

    public void poistaKortti() {
        if (onPoisto != null) {
            onPoisto.run();
        }
    }

    private void muokkaaKorttia() {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("editKortti.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root);

            EditKorttiController controller = loader.getController();
            controller.setKortti(kortti);
            controller.setKortti(kortti);

            Stage stage = new Stage();
            stage.setScene(scene);
            stage.setTitle("Muokkaa korttia");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();

            if (onMuokkaus != null) {
                onMuokkaus.run();
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }
}
