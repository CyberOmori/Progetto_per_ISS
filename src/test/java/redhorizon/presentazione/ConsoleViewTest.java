package redhorizon.presentazione;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

class ConsoleViewTest
{

    //Crea una vista simulando la console per i test
    private ConsoleView creaVista(String inputDellUtente, ByteArrayOutputStream uscita)
    {
        return new ConsoleView(
                new ByteArrayInputStream(inputDellUtente.getBytes(StandardCharsets.UTF_8)),
                new PrintStream(uscita, true, StandardCharsets.UTF_8));
    }

    @Test
    //Verifica che venga letta una riga alla volta
    void leggiInputLeggeUnaRigaAllaVolta()
    {
        ConsoleView vista = creaVista("prima\nseconda\n", new ByteArrayOutputStream());
        assertEquals("prima", vista.leggiInput());
        assertEquals("seconda", vista.leggiInput());
    }

    @Test
    //Verifica che venga restituito NULL quando non ci sono più dati da leggere
    void quandoLInputFinisceLeggiInputRestituisceNull()
    {
        ConsoleView vista = creaVista("", new ByteArrayOutputStream());
        assertNull(vista.leggiInput());
    }

    @Test
    //Verifica che il testo venga stampato correttamente a capo
    void mostraScriveIlTestoEVaACapo()
    {
        ByteArrayOutputStream uscita = new ByteArrayOutputStream();
        ConsoleView vista = creaVista("", uscita);
        vista.mostra("Ciao");
        assertEquals("Ciao" + System.lineSeparator(), uscita.toString(StandardCharsets.UTF_8));
    }

    @Test
    //Verifica che venga mostrata la domanda e restituita la risposta dell'utente
    void chiediMostraLaDomandaELeggeLaRisposta()
    {
        ByteArrayOutputStream uscita = new ByteArrayOutputStream();
        ConsoleView vista = creaVista("Marco\n", uscita);
        assertEquals("Marco", vista.chiedi("Come ti chiami? "));
        assertEquals("Come ti chiami? ", uscita.toString(StandardCharsets.UTF_8));
    }

    @Test
    //Verifica che i caratteri accentati vengano stampati correttamente
    void mostraGestisceLeLettereAccentate()
    {
        ByteArrayOutputStream uscita = new ByteArrayOutputStream();
        ConsoleView vista = creaVista("", uscita);
        vista.mostra("modalità");
        assertTrue(uscita.toString(StandardCharsets.UTF_8).contains("modalità"));
    }
}
