package fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.model;

import javafx.beans.Observable;
import javafx.beans.property.ListProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;

import java.util.List;

public class Korttipakka {
    private ObservableList<Kortti> korttiLista
            = FXCollections.observableArrayList(kortti -> new Observable[] {
                    kortti.kasiteProperty(),
                    kortti.seliteProperty()
                }
            );


/*    public Korttipakka(String otsikko, String kuvaus) {
        korttilista.addListener((ListChangeListener<Kortti>) change ->
        {
            tallenna();
        });
    }

 */

    @SuppressWarnings("unused")
    public Korttipakka() {
   /*     korttiLista.addListener((ListChangeListener<Kortti>) change ->
        {tallenna();
        });

    */
    }


    private StringProperty otsikko = new SimpleStringProperty();
    private StringProperty kuvaus = new SimpleStringProperty();
    private ListProperty<Kortti> kortit;

    public Korttipakka(String otsikko, String kuvaus) {
        setOtsikko(otsikko);
        setKuvaus(kuvaus);
    }

    public String getOtsikko() { return otsikko.get(); }
    public void setOtsikko(String otsikko) { this.otsikko.set(otsikko); }
    public StringProperty otsikkoProperty() {return this.otsikko; }

    public String getKuvaus() { return kuvaus.get(); }
    public void setKuvaus(String kuvaus) { this.kuvaus.set(kuvaus); }
    public StringProperty kuvausProperty() {return this.kuvaus; }

    public List<Kortti> getKortit() { return kortit; }
    public ListProperty<Kortti> kortitProperty() {return this.kortit; }

    public void lisaaKortti(String kasite, String selite) {
        if (kasite == null || kasite.isBlank()) {
            return;
        } else if (selite == null || selite.isBlank()) {
            return;
        }
        kasite = kasite.trim();
        selite = selite.trim();
        korttiLista.add(new Kortti(kasite, selite));
    }



}
