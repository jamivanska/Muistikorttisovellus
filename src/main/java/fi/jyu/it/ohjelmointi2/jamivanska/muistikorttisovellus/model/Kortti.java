package fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.model;

import javafx.beans.property.StringProperty;

public class Kortti {
    private StringProperty kasite;
    private StringProperty selite;

    public Kortti(String kasite, String selite) {
        setKasite(kasite);
        setSelite(selite);
    }

    @SuppressWarnings("unused")
    public Kortti() {}

    public String getKasite() { return kasite.get(); }
    public void setKasite(String kasite) { this.kasite.set(kasite); }
    public StringProperty kasiteProperty() {return this.kasite; }

    public String getSelite() { return selite.get(); }
    public void setSelite(String selite) { this.selite.set(selite); }
    public StringProperty seliteProperty() {return this.selite; }




    public void naytaKortti() {
        naytaKasite();
        IO.readln("Käännä kortti painamalla Enteriä.");
        naytaSelite();
    }

    private void naytaKasite() {
        IO.println(this.kasite);
    }

    private void naytaSelite() {
        IO.println(this.selite);
    }
}
