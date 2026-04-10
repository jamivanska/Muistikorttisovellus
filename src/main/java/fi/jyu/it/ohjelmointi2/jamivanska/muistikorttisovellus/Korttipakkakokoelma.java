package fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus;

import java.util.List;

public class Korttipakkakokoelma {
    private List<Korttipakka> pakat;

    public void lisaaPakka(Korttipakka pakka) {
        pakat.add(pakka);
    }

}
