package fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.controller;

import fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.App;
import fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.model.Kortti;
import fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.model.Korttipakka;
import fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.model.Korttipakkakokoelma;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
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
    private ScrollPane korttinakyma;
    @FXML
    private Button lisaaKorttiPakkaan;
    @FXML
    private Button lisaaPakkaPainike;
    @FXML
    private Button peruutaPainike;
    @FXML
    private Button poistakorttiPainike;
    @FXML
    private HBox korttiSailo;

    private Consumer<Korttipakka> onPakkaValmis;

    private Korttipakkakokoelma korttipakat = new Korttipakkakokoelma();
    private Korttipakka kasiteltavaKorttipakka;

    public void initialize(URL location, ResourceBundle resources) {



        lisaaPakkaPainike.setOnAction(event -> kasittelePakkaa());
        lisaaKorttiPakkaan.setOnAction(event -> avaaUudenKortinLuonti());
        peruutaPainike.setOnAction(event -> sulje());}



    private void lisaaKorttiNakymaan(Kortti k) {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("kortti.fxml"));
            Parent korttiElementti = loader.load();

            KorttiController controller = loader.getController();
            controller.naytaKortti(k);

            controller.setOnPoisto(() -> poistaKortti(k, korttiElementti) );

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

        if (otsikko.isBlank()) {
            return;
        }


        if (kasiteltavaKorttipakka == null) {
            // LUODAAN UUSI PAKKA:
            Korttipakka uusiPakka = new Korttipakka(otsikko, kuvaus);
            uusiPakka.getKortit().addAll(uusiPakka.getKortit());
            if (onPakkaValmis != null) {
                onPakkaValmis.accept(uusiPakka);
            }
        } else {
            // MUOKATAAN OLEMASSAOLEVAA PAKKAA:
            kasiteltavaKorttipakka.setOtsikko(otsikko);
            kasiteltavaKorttipakka.setKuvaus(kuvaus);

            if (onPakkaValmis != null) {
                onPakkaValmis.accept(kasiteltavaKorttipakka);
            }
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
            stage.show();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }



    public void setKorttipakka(Korttipakka kp) {
        if (kp == null) {
            System.out.println("DEBUG: Annettu pakka on NULL!");
            return; }

        kasiteltavaKorttipakka = kp;
        System.out.println("DEBUG: Ladataan pakkaa: " + kp.getOtsikko());
        System.out.println("DEBUG: Kortteja pakassa: " + kp.getKortit().size());
        otsikko.setText(kp.getOtsikko());
        kuvaus.setText(kp.getKuvaus());

        if (korttiSailo == null) {
            System.out.println("DEBUG: VIRHE! korttiSailo on NULL. Tarkista fx:id FXML-tiedostossa.");
            return;
        }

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
