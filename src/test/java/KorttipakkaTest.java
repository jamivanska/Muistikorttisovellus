import org.junit.jupiter.api.Test;
import fi.jyu.it.ohjelmointi2.jamivanska.muistikorttisovellus.model.*;

import static org.junit.jupiter.api.Assertions.*;

public class KorttipakkaTest {
    @Test
    void korttiEitallennuTyhjana() {
        IllegalArgumentException exception =
                assertThrows(IllegalArgumentException.class, () -> {
                    new Kortti("", "");
                });
        assertEquals("Korttia ei voi tallentaa tyhjänä!", exception.getMessage());
    }


}

// KUINKA IHMINEN TEKEE TESTEJÄ?????? ME NO UNDERSTAND½!!!!½½!½!½!