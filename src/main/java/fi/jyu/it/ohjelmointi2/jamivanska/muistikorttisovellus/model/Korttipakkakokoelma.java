package fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.model;

import javafx.beans.Observable;

import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import tools.jackson.core.JacksonException;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Korttipakkakokoelma {

    private final ObservableList<Korttipakka> pakat
            = FXCollections.observableArrayList(korttipakka -> new Observable[]{
            korttipakka.otsikkoProperty(),
            korttipakka.kuvausProperty(),
            korttipakka.kortitProperty()
        }
    );

    private Path tiedostopolku = Path.of("Korttipakat.json");
    private final ObjectMapper mapper = JsonMapper.builder().build();

    public Korttipakkakokoelma() {
        this("Korttipakat.json");
    }
    public Korttipakkakokoelma(String polku)
    {
        tiedostopolku = Path.of(polku);
        pakat.addListener((ListChangeListener<Korttipakka>) _ -> tallenna());
    }



    public ObservableList<Korttipakka> getPakat() {
        return pakat;
    }


    public void tallenna() {
        try {
            //if ( {
                mapper.writeValue(tiedostopolku.toFile(), pakat);
            //}
        }        catch (JacksonException je) {
            System.err.println("Korttipakka ei voi tallentua tyhjänä!" + je.getMessage());
        }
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

    public void poistaPakka(Korttipakka p) {
        if (p == null) {
            return;
        }
        pakat.remove(p);
    }

    public void lisaaPakka(Korttipakka kp) {
        if (kp == null) {
            return;
        }

        pakat.add(kp);
    }

}
