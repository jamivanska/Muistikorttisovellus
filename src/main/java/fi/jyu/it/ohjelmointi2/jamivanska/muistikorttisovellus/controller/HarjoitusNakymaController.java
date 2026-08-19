package fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.controller;

import fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.model.Kortti;
import fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.model.Korttipakka;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class HarjoitusNakymaController implements Initializable {
    @FXML
    private Label nakyvaTeksti;
    @FXML
    private Button kaannaKorttiPainike;
    @FXML
    private Button edellinenPainike;
    @FXML
    private Button seuraavaPainike;
    @FXML
    private Label montakoMonestaLabel;
    @FXML
    private Button paataHarjoitusPainike;

    private List<Kortti> sekoitettuPakka;
    private Kortti harjoiteltavaKortti;
    private int nykyinenIndeksi = 0;

    @Override
    public void initialize(URL url, ResourceBundle resources) {

        kaannaKorttiPainike.setOnAction(_ -> kaannaKortti());
        seuraavaPainike.setOnAction(_ -> naytaSeuraavaKortti());
        edellinenPainike.setOnAction(_ -> naytaEdellinenKortti());
        paataHarjoitusPainike.setOnAction(_ -> sulje());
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

        sekoitettuPakka = kp.sekoitaPakka();
        harjoiteltavaKortti = sekoitettuPakka.getFirst();
        nakyvaTeksti.setText(harjoiteltavaKortti.getKasite());
        montakoMonestaLabel.setText("1/" + sekoitettuPakka.size());
        edellinenPainike.setDisable(true);


    }

    private void paivitaNaytto() {
        harjoiteltavaKortti = sekoitettuPakka.get(nykyinenIndeksi);
        nakyvaTeksti.setText(harjoiteltavaKortti.getKasite());
        montakoMonestaLabel.setText((nykyinenIndeksi + 1) + "/" + sekoitettuPakka.size());

        edellinenPainike.setDisable(nykyinenIndeksi == 0);
        seuraavaPainike.setDisable((nykyinenIndeksi == sekoitettuPakka.size() - 1));
    }

    private void naytaSeuraavaKortti() {
        if (nykyinenIndeksi < sekoitettuPakka.size() - 1) {
            nykyinenIndeksi++;
            paivitaNaytto();
        }
    }

    private void naytaEdellinenKortti() {
        if (nykyinenIndeksi > 0) {
            nykyinenIndeksi--;
            paivitaNaytto();
        }
    }


    private void sulje() {
        Scene scene = nakyvaTeksti.getScene();
        Stage ikkuna = (Stage) scene.getWindow();
        ikkuna.close();
    }
}
