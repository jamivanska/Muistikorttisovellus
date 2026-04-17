package fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.controller;

import fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.App;
import fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.model.Kortti;
import fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.model.Korttipakka;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;


import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.function.Consumer;

public class EditPakkaController implements Initializable {

    @FXML
    private TextField otsikko;
    @FXML
    private TextField kuvaus;
    @FXML
    private Button lisaaKorttiPakkaan;
    @FXML
    private Button lisaaPakkaPainike;
    @FXML
    private Button peruutaPainike;
    @FXML
    private HBox korttiSailo;

    private Consumer<Korttipakka> onPakkaValmis;
    private Korttipakka kasiteltavaKorttipakka;

    public void initialize(URL location, ResourceBundle resources) {


        lisaaPakkaPainike.setOnAction(_ -> kasittelePakkaa());
        lisaaKorttiPakkaan.setOnAction(_ -> avaaUudenKortinLuonti());
        peruutaPainike.setOnAction(_ -> sulje());
    }


    private void lisaaKorttiNakymaan(Kortti k) {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("kortti.fxml"));
            Parent korttiElementti = loader.load();

            KorttiController controller = loader.getController();
            controller.naytaKortti(k);

            controller.setOnPoisto(() -> {
                poistaKortti(k, korttiElementti);

                if (onPakkaValmis != null) {
                    onPakkaValmis.accept(kasiteltavaKorttipakka);
                }
            });

            controller.setOnMuokkaus(() -> {
                controller.naytaKortti(k);

                if (onPakkaValmis != null) {
                    onPakkaValmis.accept(kasiteltavaKorttipakka);
                }
            });

            korttiSailo.getChildren().add(korttiElementti);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void poistaKortti(Kortti k, Parent korttiKomponentti) {
        kasiteltavaKorttipakka.getKortit().remove(k);
        korttiSailo.getChildren().remove(korttiKomponentti);
    }


    public void kasittelePakkaa() {
        String otsikko = this.otsikko.getText();
        String kuvaus = this.kuvaus.getText();


        // LUODAAN UUSI PAKKA:
        Korttipakka uusiPakka = new Korttipakka(otsikko, kuvaus);
        if (onPakkaValmis != null) {
            onPakkaValmis.accept(uusiPakka);
        }
        sulje();
    }

    public void avaaUudenKortinLuonti() {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("editKortti.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root);

            EditKorttiController controller = loader.getController();
            controller.setKorttiCallback(uusiKortti -> {
                kasiteltavaKorttipakka.lisaaKorttiPakkaan(uusiKortti);
                lisaaKorttiNakymaan(uusiKortti);
            });

            Stage stage = new Stage();
            stage.setScene(scene);
            stage.setTitle("Luo uusi kortti");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    public void setKorttipakka(Korttipakka kp) {
        if (kp == null) {
            return;
        }

        kasiteltavaKorttipakka = kp;
        otsikko.setText(kp.getOtsikko());
        kuvaus.setText(kp.getKuvaus());

        korttiSailo.getChildren().clear();
        for (Kortti k : kp.getKortit()) {
            lisaaKorttiNakymaan(k);
        }
    }

    private void sulje() {
        Scene scene = otsikko.getScene();
        Stage ikkuna = (Stage) scene.getWindow();
        ikkuna.close();
    }

    public void setOnPakkaValmis(Consumer<Korttipakka> callback) {
        this.onPakkaValmis = callback;
    }


}
