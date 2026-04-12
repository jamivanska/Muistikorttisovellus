package fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.controller;

import fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.model.Korttipakka;
import fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.model.Kortti;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.control.TextArea;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;

public class UusiKorttiController implements Initializable {
    Kortti muokattavakortti;

    Korttipakka muokattavaPakka;
    @FXML
    private TextField kasiteKentta;
    @FXML
    private TextArea seliteLaatikko;
    @FXML
    private Button lisaaKorttiPakkaanPainike;
    @FXML
    private Button peruutaPainike;

    private Korttipakka korttipakka = new Korttipakka();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        lisaaKorttiPakkaanPainike.setOnAction(event -> lisaaKortti(muokattavaPakka));
        peruutaPainike.setOnAction(event -> sulje());
    }

    public void sulje() {
        Scene scene = kasiteKentta.getScene();
        Stage ikkuna = (Stage) scene.getWindow();
        ikkuna.close();
    }

    public void lisaaKortti(Korttipakka kp) {
        String kasite = kasiteKentta.getText();
        String selite = seliteLaatikko.getText();
        kp.lisaaKortti(kasite, selite);
        kasiteKentta.clear();
        seliteLaatikko.clear();
    }

    public void luoKortti(Kortti k) {


    }

}
