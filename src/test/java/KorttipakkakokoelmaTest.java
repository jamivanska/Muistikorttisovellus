import fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.model.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class KorttipakkakokoelmaTest {

    @TempDir
    Path testikpKokoelmat;

    @Test
    void testTallennusJaLataus() {
        Path testiTiedosto = testikpKokoelmat.resolve("testipakat.json");
        Korttipakkakokoelma kokoelma = new Korttipakkakokoelma(testiTiedosto.toString());

        Korttipakka p = new Korttipakka("Otsikko", "Kuvaus");
        p.lisaaKorttiPakkaan(new Kortti("Termi", "Selitys"));
        kokoelma.lisaaPakka(p);

        Korttipakkakokoelma lataaja = new Korttipakkakokoelma(testiTiedosto.toString());
        lataaja.lataa();

        assertEquals(1, lataaja.getPakat().size());
        assertEquals("Otsikko", lataaja.getPakat().getFirst().getOtsikko());
        assertEquals(1, lataaja.getPakat().getFirst().getKortit().size());
    }

    @Test
    void testPoistoSailyyLatauksenYli() {
        Path testiPolku = testikpKokoelmat.resolve("pysyvyys_testi.json");
        Korttipakkakokoelma kokoelma = new Korttipakkakokoelma(testiPolku.toString());

        Korttipakka poistettava = new Korttipakka("Poistettava", "Testi");
        poistettava.lisaaKorttiPakkaan(new Kortti("testi1", "teti2"));
        kokoelma.lisaaPakka(poistettava);


        assertEquals(1, kokoelma.getPakat().size(), "Pakan lisäys epäonnistui alkutilanteessa");

        kokoelma.poistaPakka(poistettava);
        assertEquals(0, kokoelma.getPakat().size(), "Pakka ei poistunut muistista");

        Korttipakkakokoelma uusiKokoelma = new Korttipakkakokoelma(testiPolku.toString());
        uusiKokoelma.lataa();

        assertTrue(uusiKokoelma.getPakat().isEmpty(),
                "Poistettu pakka ilmestyi takaisin tiedostosta ladattaessa!");
    }

}
