package fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.model;

import javafx.beans.Observable;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import tools.jackson.core.JacksonException;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.SerializationFeature;
import tools.jackson.databind.json.JsonMapper;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Korttipakkakokoelma {

    private Korttipakka korttipakka;
    @SuppressWarnings("FieldMayBeFinal")
    private ObservableList<Korttipakka> pakat
            = FXCollections.observableArrayList(korttipakka -> new Observable[]{
            korttipakka.otsikkoProperty(),
            korttipakka.kuvausProperty(),
            korttipakka.kortitProperty()
        }
    );

    private final Path tiedostopolku = Path.of("Korttipakat.json");
    private final ObjectMapper mapper = JsonMapper.builder().build();

   /* public Korttipakkakokoelma() {
        pakat.addListener((ListChangeListener<Korttipakka>) change -> {
           while (change.next()) {
               if (change.wasAdded() || change.wasRemoved() || change.wasUpdated()) {
                   tallenna();
               }
           }
        });
    }
    */

    public Korttipakkakokoelma() {
        mapper.registeredModules();
    }


    public ObservableList<Korttipakka> getPakat() {
        return pakat;
    }

    public void tallenna() {
        mapper.writeValue(tiedostopolku, pakat);
    }

    public void lataa() {
        if (Files.notExists(tiedostopolku)) {
            return;
        }
        try {
            List<Korttipakka> kaikkiPakat = mapper.readValue(tiedostopolku, new TypeReference<>() {});
            pakat.addAll(kaikkiPakat);
        } catch (JacksonException je) {
            IO.println("JSONin lukeminen epäonnistui: " + je.getMessage());
        }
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

    public void poistaPakka(Korttipakka p) {
        if (p == null) {
            return;
        }
        pakat.remove(p);
    }

}
