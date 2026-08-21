import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.model.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class KorttipakkaTest {



    private Korttipakka testiPakka = new Korttipakka();

    @BeforeEach
    void setUp() {
        testiPakka = new Korttipakka("Testipakka", "Kuvaus");
    }

    @Test
    void testLisaaKortti() {
        testiPakka.lisaaKorttiPakkaan(new Kortti("Kysymys", "Vastaus"));
        assertEquals(1, testiPakka.getKortit().size());
    }

    @Test
    void testSekoitaPakkaEiHavitaKortteja() {
        testiPakka.lisaaKorttiPakkaan(new Kortti("1", "A"));
        testiPakka.lisaaKorttiPakkaan(new Kortti("2", "B"));
        testiPakka.lisaaKorttiPakkaan(new Kortti("3", "C"));

        List<Kortti> sekoitettu = testiPakka.sekoitaPakka();
        assertEquals(3, sekoitettu.size(), "Korttien määrä ei saa muuttua sekoittaessa");
    }

    @Test
    void testPoistaKortti() {
        Kortti kortti = new Kortti("1", "A");
        testiPakka.lisaaKorttiPakkaan(kortti);
        testiPakka.lisaaKorttiPakkaan(new Kortti("2", "B"));
        testiPakka.poistaKortti(kortti);

        assertEquals(1, testiPakka.getKortit().size(), "Korttien määrä tulee olla 1.");

    }
}

// KUINKA IHMINEN TEKEE TESTEJÄ?????? ME NO UNDERSTAND½!!!!½½!½!½!