package fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.model;

import javafx.beans.Observable;
import javafx.beans.property.ListProperty;
import javafx.beans.property.SimpleListProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Korttipakka {
    private ObservableList<Kortti> kortit
            = FXCollections.observableArrayList(kortti -> new Observable[] {
                    kortti.kasiteProperty(),
                    kortti.seliteProperty()
                }
            );

    public Korttipakka() {}


    public Korttipakka(String otsikko, String kuvaus) {
        setOtsikko(otsikko);
        setKuvaus(kuvaus);
    }


    private StringProperty otsikko = new SimpleStringProperty();
    private StringProperty kuvaus = new SimpleStringProperty();
    private ListProperty<Kortti> kortteja = new SimpleListProperty<>();


    public String getOtsikko() { return otsikko.get(); }
    public void setOtsikko(String otsikko) { this.otsikko.set(otsikko); }
    public StringProperty otsikkoProperty() {return this.otsikko; }

    public String getKuvaus() { return kuvaus.get(); }
    public void setKuvaus(String kuvaus) { this.kuvaus.set(kuvaus); }
    public StringProperty kuvausProperty() {return this.kuvaus; }

    public List<Kortti> getKortit() { return this.kortit; }
    public void setKortit(List<Kortti> lista) {
        kortit.clear();
        if (lista != null) { kortit.addAll(lista); }
    }
    public ListProperty<Kortti> kortitProperty() {return this.kortteja; }

public void lisaaKorttiPakkaan(Kortti k) {
        kortit.add(k);
}

public List<Kortti> sekoitaPakka() {
    Collections.shuffle(this.getKortit());
    List<Kortti> korttiPakkaKopio = this.getKortit();
    Collections.shuffle(korttiPakkaKopio);
    return korttiPakkaKopio;
}

}
