package fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus;

public class Kortti {
    private final String kasite;
    private final String selite;

    public Kortti(String kasite, String selite) {
        this.kasite = kasite;
        this.selite = selite;
    }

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
