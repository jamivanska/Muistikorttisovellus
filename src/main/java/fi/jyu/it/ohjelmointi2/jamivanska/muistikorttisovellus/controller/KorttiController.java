package fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.controller;

import fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.model.Kortti;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class KorttiController {
    @FXML
    private Label kortinKasite;
    @FXML
    private Label kortinSelite;

    public void naytaKortti(Kortti kortti) {
        kortinKasite.setText(kortti.getKasite());
        kortinSelite.setText(kortti.getSelite());
    }
}
