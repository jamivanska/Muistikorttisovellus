import fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.model.Kortti;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class KorttiTest {
    @Test
    void testKonstruktoriAsettaaArvot() {
        Kortti k = new Kortti("Kissa", "Cat");
        assertEquals("Kissa", k.getKasite());
        assertEquals("Cat", k.getSelite());
    }

    @Test
    void testTyhjaKasiteHeittaaPoikkeuksen() {
        // Testataan, että tyhjä merkkijono tai välilyönnit epäonnistuvat
        assertThrows(IllegalArgumentException.class, () -> new Kortti("  ", "Selite"));
    }
    @Test
    void testTyhjaKentatHeittavatPoikkeuksen() {
        // Varmistetaan, ettei tyhjä merkkijono TAI pelkkiä välilyöntejä sisältävä mene läpi
        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> new Kortti("", "Selite")),
                () -> assertThrows(IllegalArgumentException.class, () -> new Kortti("Käsite", "   ")),
                () -> assertThrows(IllegalArgumentException.class, () -> new Kortti("  ", "  "))
        );
    }

    @Test
    void testPropertytToimivat() {
        Kortti k = new Kortti("Alku", "Original");
        k.setKasite("Uusi");
        assertEquals("Uusi", k.kasiteProperty().get());
    }
}
