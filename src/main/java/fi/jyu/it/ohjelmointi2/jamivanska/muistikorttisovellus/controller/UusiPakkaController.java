package fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.controller;

import fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.model.Kortti;
import fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.model.Korttipakka;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextField;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Button;

import java.awt.*;
import java.net.URL;
import java.util.ResourceBundle;

public class UusiPakkaController implements Initializable {

    @FXML
    private TextField otsikko;
    @FXML
    private TextField kuvaus;
    @FXML
    private ScrollPane korttinakyma;
    @FXML
    private Button lisaaKorttiPakkaan;
    @FXML
    private Button lisaaPakkaPainike;

    private Korttipakka korttipakka = new Korttipakka();

    public void initialize(URL location, ResourceBundle resources) {
        lisaaPakkaPainike.setOnAction(event -> lisaaUusiPakka());
        lisaaKorttiPakkaan.setOnAction(event -> lisaaKorttiPakkaan());
    }

    public void lisaaUusiPakka() {
        System.out.println("Otsikko-olio: " + otsikko);
        System.out.println("Kuvaus-olio: " + this.kuvaus);
        System.out.println("Korttipakka-olio: " + korttipakka);
    }

    public void lisaaKorttiPakkaan() {

    }

    public void setKorttipakka(Korttipakka kp) {
        this.korttipakka = kp;
    }

}
