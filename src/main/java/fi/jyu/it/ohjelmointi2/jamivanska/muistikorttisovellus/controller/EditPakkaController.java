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
    private HBox korttiSailo;

    private Consumer<Korttipakka> onPakkaValmis;

    private Korttipakkakokoelma korttipakat = new Korttipakkakokoelma();
    private Korttipakka kasiteltavaKorttipakka = new Korttipakka();

    public void initialize(URL location, ResourceBundle resources) {



        lisaaPakkaPainike.setOnAction(event -> lisaaUusiPakka());
        lisaaKorttiPakkaan.setOnAction(event -> avaaUudenKortinLuonti());
        peruutaPainike.setOnAction(event -> sulje());
    }



    private void lisaaKorttiNakymaan(Kortti k) {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("kortti.fxml"));
            VBox korttiElementti = loader.load();

            KorttiController controller = loader.getController();
            controller.naytaKortti(k);

            korttiSailo.getChildren().add(korttiElementti);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void lisaaUusiPakka() {
        String otsikko = this.otsikko.getText();
        String kuvaus = this.kuvaus.getText();

        if (otsikko == null || otsikko.isBlank()) {
            return;
        }
        if (kuvaus == null || kuvaus.isBlank()) {
            return;
        }

        kasiteltavaKorttipakka.setOtsikko(otsikko);
        kasiteltavaKorttipakka.setKuvaus(kuvaus);

        if (this.onPakkaValmis != null) {
            this.onPakkaValmis.accept(kasiteltavaKorttipakka);
        }

        sulje();
    }

    public void avaaUudenKortinLuonti() {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("lisaaKortti.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root);

            UusiKorttiController controller = loader.getController();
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
        this.kasiteltavaKorttipakka = kp;
        otsikko.setText(kp.getOtsikko());
        kuvaus.setText(kp.getOtsikko());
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
