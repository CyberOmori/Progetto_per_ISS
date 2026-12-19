package redhorizon.presentazione;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

class ConsoleViewTest {

    private ConsoleView creaVista(String inputDellUtente, ByteArrayOutputStream uscita) {
        return new ConsoleView(
                new ByteArrayInputStream(inputDellUtente.getBytes(StandardCharsets.UTF_8)),
                new PrintStream(uscita, true, StandardCharsets.UTF_8));
    }

    @Test
    void leggiInputLeggeUnaRigaAllaVolta() {
        ConsoleView vista = creaVista("prima\nseconda\n", new ByteArrayOutputStream());
        assertEquals("prima", vista.leggiInput());
        assertEquals("seconda", vista.leggiInput());
    }

    @Test
    void quandoLInputFinisceLeggiInputRestituisceNull() {
        ConsoleView vista = creaVista("", new ByteArrayOutputStream());
        assertNull(vista.leggiInput());
    }

    @Test
    void mostraScriveIlTestoEVaACapo() {
        ByteArrayOutputStream uscita = new ByteArrayOutputStream();
        ConsoleView vista = creaVista("", uscita);
        vista.mostra("Ciao");
        assertEquals("Ciao" + System.lineSeparator(), uscita.toString(StandardCharsets.UTF_8));
    }

    @Test
    void chiediMostraLaDomandaELeggeLaRisposta() {
        ByteArrayOutputStream uscita = new ByteArrayOutputStream();
        ConsoleView vista = creaVista("Marco\n", uscita);
        assertEquals("Marco", vista.chiedi("Come ti chiami? "));
        assertEquals("Come ti chiami? ", uscita.toString(StandardCharsets.UTF_8));
    }

    @Test
    void mostraGestisceLeLettereAccentate() {
        ByteArrayOutputStream uscita = new ByteArrayOutputStream();
        ConsoleView vista = creaVista("", uscita);
        vista.mostra("modalità");
        assertTrue(uscita.toString(StandardCharsets.UTF_8).contains("modalità"));
    }
}
