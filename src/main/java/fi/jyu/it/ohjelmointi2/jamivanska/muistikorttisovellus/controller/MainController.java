package fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.controller;

import fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.App;
import fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.model.Korttipakka;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableView;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class MainController implements Initializable {

    @FXML
    private Button uusiKorttipakka;

    @FXML
    private Button harjoittelePakalla;

    @FXML
    private Button muokkaaPakkaa;

    @FXML
    private TableView<Korttipakka> korttipakkaLista;

    private Korttipakka korttipakka = new Korttipakka();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {



         uusiKorttipakka.setOnAction(event -> avaaUudenPakanLuonti());

    }

    public void avaaUudenPakanLuonti() {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("lisaaPakka.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root);

            UusiPakkaController controller = loader.getController();
            controller.setKorttipakka(this.korttipakka);

            Stage dialogi = new Stage();
            dialogi.setScene(scene);

            dialogi.setTitle("Luo uusi pakka");
            dialogi.setMinHeight(400);
            dialogi.setMinWidth(500);
            dialogi.initModality(Modality.APPLICATION_MODAL);

            dialogi.showAndWait();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
