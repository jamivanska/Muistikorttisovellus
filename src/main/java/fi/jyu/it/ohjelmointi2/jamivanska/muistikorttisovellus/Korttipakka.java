package fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus;

import java.util.List;

public class Korttipakka {
    private String otsikko;
    private String kuvaus;
    private List<Kortti> kortit;

    public String getOtsikko() {
        return otsikko;
    }

    public void setOtsikko(String otsikko) {
        this.otsikko = otsikko;
    }

    public String getKuvaus() {
        return kuvaus;
    }

    public void setKuvaus(String kuvaus) {
        this.kuvaus = kuvaus;
    }

    public List<Kortti> getKortit() {
        return kortit;
    }

    public void setKortit(List<Kortti> kortit) {
        this.kortit = kortit;
    }

    public Korttipakka(String otsikko, String kuvaus) {
        this.otsikko = otsikko;
        this.kuvaus = kuvaus;
    }

    public Korttipakka(String otsikko) {
        this.otsikko = otsikko;
        kuvaus = null;
    }

    public void lisaaKortti(Kortti kortti) {
        kortit.add(kortti);
    }


}
