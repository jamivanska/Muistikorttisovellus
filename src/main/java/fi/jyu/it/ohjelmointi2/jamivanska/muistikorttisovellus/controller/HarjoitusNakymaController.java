package fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.controller;

import fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.model.Kortti;
import fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.model.Korttipakka;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.*;

public class HarjoitusNakymaController implements Initializable {
    @FXML
    private Label nakyvaTeksti;
    @FXML
    private Button kaannaKorttiPainike;
    @FXML
    private Button edellinenPainike;
    @FXML
    private Button seuraavaPainike;

    private Korttipakka harjoiteltavaPakka;
    private List<Kortti> sekoitettuPakka;
    private Kortti harjoiteltavaKortti;

    @Override
    public void initialize(URL url, ResourceBundle resources) {

        kaannaKorttiPainike.setOnAction(event -> kaannaKortti());
        seuraavaPainike.setOnAction(event -> naytaSeuraavaKortti());
        edellinenPainike.setOnAction(event -> naytaEdellinenKortti());
    }


    private void kaannaKortti() {
        String nakyvaTekstiStr = nakyvaTeksti.getText();
        if (nakyvaTekstiStr.equals(harjoiteltavaKortti.getKasite())) {
            nakyvaTeksti.setText(harjoiteltavaKortti.getSelite());
        } else {
            nakyvaTeksti.setText(harjoiteltavaKortti.getKasite());
        }
    }


    public void setKorttipakka(Korttipakka kp) {
        if (kp == null) {
            return;
        }

        harjoiteltavaPakka = kp;
        sekoitettuPakka = kp.sekoitaPakka();
        harjoiteltavaKortti = sekoitettuPakka.getFirst();
        nakyvaTeksti.setText(harjoiteltavaKortti.getKasite());
        edellinenPainike.setDisable(true);


    }

    private void naytaSeuraavaKortti() {
        int harjoitusKortinIndeksi = harjoiteltavaPakka.getKortit().indexOf(harjoiteltavaKortti);

        if (harjoiteltavaPakka.getKortit().size() == harjoitusKortinIndeksi) {
            return;
        }

        harjoiteltavaKortti = harjoiteltavaPakka.getKortit().get(harjoitusKortinIndeksi + 1);

        if (harjoiteltavaPakka.getKortit().size() -1 <= harjoitusKortinIndeksi + 1) {
            seuraavaPainike.setDisable(true);
        } else { edellinenPainike.setDisable(false); }

        kaannaKortti();
    }

    private void naytaEdellinenKortti() {
        int harjoitusKortinIndeksi = harjoiteltavaPakka.getKortit().indexOf(harjoiteltavaKortti);

        if (harjoitusKortinIndeksi == 0) {
            edellinenPainike.setDisable(true);
            return;
        }

        harjoiteltavaKortti = harjoiteltavaPakka.getKortit().get(harjoitusKortinIndeksi - 1);

        if (0 >= harjoitusKortinIndeksi - 1) {
            edellinenPainike.setDisable(true);
        } else { seuraavaPainike.setDisable(false); }

        kaannaKortti();
    }
}
