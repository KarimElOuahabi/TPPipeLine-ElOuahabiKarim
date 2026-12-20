package ma.tp;

import org.junit.Test;
import static org.junit.Assert.*;

public class AtelierSastTest {
    @Test public void encodeLesCaracteresReserves() {
        assertEquals("<p>A &amp; &lt;B&gt;</p>", AtelierSast.renduDansTexteHtml("A & <B>"));
    }

    @Test public void compareLesContenus() {
        String copie = new StringBuilder("test").toString();
        assertTrue(AtelierSast.memeNom("test", copie));
        assertFalse(AtelierSast.memeNom("test", null));
    }
}
