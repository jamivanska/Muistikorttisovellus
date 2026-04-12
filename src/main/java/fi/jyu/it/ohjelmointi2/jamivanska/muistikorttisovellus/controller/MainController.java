package fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.controller;

import fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.App;
import fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.model.Korttipakka;
import fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.model.Korttipakkakokoelma;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;

import java.io.IOException;
import java.net.URL;
import java.util.Comparator;
import java.util.ResourceBundle;

import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class MainController implements Initializable {
    private ObservableList<Korttipakka> pakat = FXCollections.observableArrayList();

    @FXML
    private Button uusiKorttipakkaPainike;

    @FXML
    private Button harjoittelePakallaPainike;

    @FXML
    private Button muokkaaPakkaaPainike;

    @FXML
    private TableView<Korttipakka> korttipakkaLista;

    private Korttipakka korttipakka = new Korttipakka();
    private Korttipakkakokoelma korttipakat = new Korttipakkakokoelma();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        korttipakkaLista.setItems(pakat);

        TableColumn<Korttipakka, String> otsikkosarake = new TableColumn<>("Otsikko");
        otsikkosarake.setCellValueFactory(cd -> cd.getValue().otsikkoProperty());
        korttipakkaLista.getColumns().add(otsikkosarake);

        TableColumn<Korttipakka, String> kuvausSarake = new TableColumn<>("Kuvaus");
        kuvausSarake.setCellValueFactory(cd -> cd.getValue().kuvausProperty());
        korttipakkaLista.getColumns().add(kuvausSarake);


        korttipakat.lataa();

        uusiKorttipakkaPainike.setOnAction(event -> avaaUudenPakanLuonti(korttipakka));
        harjoittelePakallaPainike.setOnAction(event -> harjoittelePakalla(korttipakka));
        muokkaaPakkaaPainike.setOnAction(event -> muokkaaPakkaa(korttipakka));

    }

    public void avaaUudenPakanLuonti(Korttipakka kp) {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("lisaaPakka.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root);

            EditPakkaController controller = loader.getController();
            controller.setKorttipakka(kp);

            controller.setOnPakkaValmis(uusiPakka -> {
                this.pakat.add(uusiPakka);
            });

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

    public void muokkaaPakkaa(Korttipakka kp) {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("lisaaPakka.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root);

            EditPakkaController controller = loader.getController();
            controller.setKorttipakka(kp);

            Stage dialogi = new Stage();
            dialogi.setScene(scene);

            dialogi.setTitle("Muokkaa pakkaa");
            dialogi.setMinHeight(400);
            dialogi.setMinWidth(500);
            dialogi.initModality(Modality.APPLICATION_MODAL);

            dialogi.showAndWait();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void harjoittelePakalla(Korttipakka kp) {

    }
}
