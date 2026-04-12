package fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.model;

import javafx.beans.Observable;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;

import java.util.List;

public class Korttipakkakokoelma {
    @SuppressWarnings("FieldMayBeFinal")
    private ObservableList<Korttipakka> pakat
            = FXCollections.observableArrayList(korttipakka -> new Observable[]{
            korttipakka.otsikkoProperty(),
            korttipakka.kuvausProperty(),
            korttipakka.kortitProperty()
        }
    );

    public Korttipakkakokoelma() {
        pakat.addListener((ListChangeListener<Korttipakka>) change -> {
           // tallenna();
        });
    }

    public ObservableList<Korttipakka> getPakat() {
        return pakat;
    }


    public void lisaaPakka(String otsikko, String kuvaus) {
       if (otsikko == null || otsikko.isBlank()) {
           return;
       } else if (kuvaus == null || kuvaus.isBlank()) {
           return;
       }
       otsikko = otsikko.trim();
       kuvaus = kuvaus.trim();

       pakat.add(new Korttipakka(otsikko, kuvaus));
    }

}
