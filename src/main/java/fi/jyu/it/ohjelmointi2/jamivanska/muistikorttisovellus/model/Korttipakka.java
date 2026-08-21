package fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.model;

import javafx.beans.Observable;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Korttipakka {

    private final StringProperty otsikko = new SimpleStringProperty();
    private final StringProperty kuvaus = new SimpleStringProperty();
    private final ObservableList<Kortti> kortit
            = FXCollections.observableArrayList(kortti -> new Observable[]{
                    kortti.kasiteProperty(),
                    kortti.seliteProperty()
            }
    );
    public Korttipakka() {
    }
    public Korttipakka(String otsikko, String kuvaus) {
        if (otsikko.isBlank()) {
            throw new IllegalArgumentException("Korttipakalla ei ole otsikkoa!");
        }
        setOtsikko(otsikko);
        setKuvaus(kuvaus);
    }

    public String getOtsikko() {
        return otsikko.get();
    }

    public void setOtsikko(String otsikko) {
        this.otsikko.set(otsikko);
    }

    public StringProperty otsikkoProperty() {
        return this.otsikko;
    }

    public String getKuvaus() {
        return kuvaus.get();
    }

    public void setKuvaus(String kuvaus) {
        this.kuvaus.set(kuvaus);
    }

    public StringProperty kuvausProperty() {
        return this.kuvaus;
    }

    public List<Kortti> getKortit() {
        return this.kortit;
    }

    @SuppressWarnings("unused")
    public void setKortit(List<Kortti> lista) {

        kortit.clear();

        if (lista != null) {
            kortit.addAll(lista);
        }
    }

    public void poistaKortti(Kortti kortti) {
        kortit.remove(kortti);
    }

    public ObservableList<Kortti> kortitProperty() {
        return this.kortit;
    }

    public void lisaaKorttiPakkaan(Kortti k) {
        kortit.add(k);
    }

    public List<Kortti> sekoitaPakka() {
        List<Kortti> korttiPakkaKopio = new ArrayList<>(this.getKortit());
        Collections.shuffle(korttiPakkaKopio);
        return korttiPakkaKopio;
    }

}
