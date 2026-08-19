package fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.controller;

import fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.model.Kortti;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.effect.DropShadow;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;
import java.util.function.Consumer;

public class EditKorttiController implements Initializable {
    @FXML
    private TextField kasiteKentta;
    @FXML
    private TextArea seliteLaatikko;
    @FXML
    private Button lisaaKorttiPakkaanPainike;
    @FXML
    private Button peruutaPainike;
    private Consumer<Kortti> korttiCallback;
    private Kortti muokattavaKortti;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        lisaaKorttiPakkaanPainike.setOnAction(_ -> lisaaKortti());
        peruutaPainike.setOnAction(_ -> sulje());
    }

    public void sulje() {
        Scene scene = seliteLaatikko.getScene();
        Stage ikkuna = (Stage) scene.getWindow();
        ikkuna.close();
    }


    public void setKorttiCallback(Consumer<Kortti> callback) {
        this.korttiCallback = callback;
    }

    public void setKortti(Kortti k) {
        muokattavaKortti = k;
        kasiteKentta.setText(k.getKasite());
        seliteLaatikko.setText(k.getSelite());
    }

    private void lisaaKortti() {
        String kasite = kasiteKentta.getText();
        String selite = seliteLaatikko.getText();

        DropShadow varoitus = new DropShadow();
        varoitus.setColor(Color.RED);
        varoitus.setRadius(20.0);
        varoitus.setSpread(0.3);

        if (kasite == null || kasite.isBlank()) {
            kasiteKentta.setPromptText("Syötä kortille nimi");
            kasiteKentta.setEffect(varoitus);
            throw new IllegalArgumentException("Käsite ei voi olla tyhjä!");
        }

        kasiteKentta.setEffect(null);

        if (selite == null || selite.isBlank()) {
            seliteLaatikko.setPromptText("Syötä kortille selite:");
            seliteLaatikko.setEffect(varoitus);
            throw new IllegalArgumentException("Selite ei voi olla tyhjä!");
        }

        seliteLaatikko.setEffect(null);

        kasite = kasite.trim();
        selite = selite.trim();

        if (muokattavaKortti != null) {
            muokattavaKortti.setKasite(kasite);
            muokattavaKortti.setSelite(selite);

            if (korttiCallback != null) {
                korttiCallback.accept(muokattavaKortti);
            }

            sulje();
        } else {
            Kortti uusiKortti = new Kortti(kasite, selite);

            if (korttiCallback != null) {
                korttiCallback.accept(uusiKortti);
            }

            kasiteKentta.clear();
            seliteLaatikko.clear();
            kasiteKentta.requestFocus();
        }
    }
}
