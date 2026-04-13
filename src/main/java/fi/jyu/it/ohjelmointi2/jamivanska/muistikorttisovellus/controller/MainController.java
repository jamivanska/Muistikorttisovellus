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
    private Button poistaPakkaPainike;
    @FXML
    private TableView<Korttipakka> korttipakkaLista;
    private Korttipakkakokoelma korttipakat = new Korttipakkakokoelma();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        korttipakkaLista.setItems(korttipakat.getPakat());

        TableColumn<Korttipakka, String> otsikkosarake = new TableColumn<>("Otsikko");
        otsikkosarake.setCellValueFactory(cd -> cd.getValue().otsikkoProperty());
        korttipakkaLista.getColumns().add(otsikkosarake);

        TableColumn<Korttipakka, String> kuvausSarake = new TableColumn<>("Kuvaus");
        kuvausSarake.setCellValueFactory(cd -> cd.getValue().kuvausProperty());
        korttipakkaLista.getColumns().add(kuvausSarake);


        korttipakat.lataa();

        uusiKorttipakkaPainike.setOnAction(event -> avaaUudenPakanLuonti());
        harjoittelePakallaPainike.setOnAction(event -> harjoittelePakalla());
        muokkaaPakkaaPainike.setOnAction(event -> muokkaaPakkaa());
        poistaPakkaPainike.setOnAction(event -> poistaPakka());

    }

    public void avaaUudenPakanLuonti() {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("editPakka.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root);

            EditPakkaController controller = loader.getController();
            controller.setKorttipakka(new Korttipakka());

            controller.setOnPakkaValmis(uusiPakka -> {
                korttipakat.getPakat().add(uusiPakka);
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

    public void muokkaaPakkaa() {
        Korttipakka valittu = korttipakkaLista.getSelectionModel().getSelectedItem();

        if (valittu == null) {
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("editPakka.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root);

            EditPakkaController controller = loader.getController();

            controller.setKorttipakka(valittu);

            controller.setOnPakkaValmis(pakka -> {
                korttipakkaLista.refresh();
                korttipakat.tallenna();
            });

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

    public void harjoittelePakalla() {
        Korttipakka valittuPakka = korttipakkaLista.getSelectionModel().getSelectedItem();

        if (valittuPakka == null) {
            return;
        }

        try {
            Stage stage = new Stage();
            FXMLLoader loader = new FXMLLoader(App.class.getResource("harjoitusNakyma.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root);

            HarjoitusNakymaController controller = loader.getController();
            controller.setKorttipakka(valittuPakka);

            stage.setScene(scene);
            stage.setTitle("Harjoitellaan korttipakkaa");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.show();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void poistaPakka() {
        Korttipakka valittuPakka = korttipakkaLista.getSelectionModel().getSelectedItem();

        if (valittuPakka == null) {
            return;
        }
        korttipakat.poistaPakka(valittuPakka);
    }
}
