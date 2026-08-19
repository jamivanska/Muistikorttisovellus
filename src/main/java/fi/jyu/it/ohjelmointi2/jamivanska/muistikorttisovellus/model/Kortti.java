package fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.model;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Kortti {
    private final StringProperty kasite = new SimpleStringProperty("");
    private final StringProperty selite = new SimpleStringProperty("");


    public Kortti(String kasite, String selite) {
        if (kasite.isBlank()) {
            throw new IllegalArgumentException("Kortilla täytyy olla nimi!");
        }
        if (selite.isBlank()) {
            throw new IllegalArgumentException("Kortilla täytyy olla selite!");
        }
        setKasite(kasite);
        setSelite(selite);
    }

    @SuppressWarnings("unused")
    public Kortti() {
    }

    public String getKasite() {
        return kasite.get();
    }

    public void setKasite(String kasite) {
        this.kasite.set(kasite);
    }

    public StringProperty kasiteProperty() {
        return this.kasite;
    }

    public String getSelite() {
        return selite.get();
    }

    public void setSelite(String selite) {
        this.selite.set(selite);
    }

    public StringProperty seliteProperty() {
        return this.selite;
    }
}
