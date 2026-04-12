package fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.controller;

import fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.model.Kortti;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;

public class KorttiController {
    @FXML
    private Label kortinKasite;
    @FXML
    private Label kortinSelite;
    @FXML
    private Button poistaKorttiPainike;

    private Kortti tamaKortti;
    private Runnable onPoisto;

    public void naytaKortti(Kortti kortti) {
        kortinKasite.setText(kortti.getKasite());
        kortinSelite.setText(kortti.getSelite());
    }

    public void setOnPoisto(Runnable callback) {
        this.onPoisto = callback;
    }

    public void poistaKortti() {
        System.out.println("DEBUG: Kortin poistonappia painettu!");
        if (onPoisto != null) {
            onPoisto.run();
        } else {
            System.out.println("DEBUG: onPoisto-callback on NULL!");
        }
    }
}
