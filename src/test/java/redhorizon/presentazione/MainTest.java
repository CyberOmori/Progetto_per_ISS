package redhorizon.presentazione;

import org.junit.jupiter.api.Test;
import redhorizon.logica.GameManager;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

/** Prova di una partita intera: "scriviamo" i comandi e controlliamo cosa viene mostrato. */
class MainTest {

    private String gioca(String inputDellUtente, GameManager gestore) {
        ByteArrayOutputStream uscita = new ByteArrayOutputStream();
        ConsoleView vista = new ConsoleView(
                new ByteArrayInputStream(inputDellUtente.getBytes(StandardCharsets.UTF_8)),
                new PrintStream(uscita, true, StandardCharsets.UTF_8));
        new Main().avvia(vista, gestore);
        return uscita.toString(StandardCharsets.UTF_8);
    }

    @Test
    void partitaSingolaCompleta() {
        GameManager gestore = new GameManager();
        String testo = gioca("1\nMarco\nmuoviti Foresta\nraccogli Frutti rossi\nesamina Frutti rossi\nesci\n", gestore);

        assertTrue(testo.contains("In modalità singola il tuo ruolo è Ingegnere"));
        assertTrue(testo.contains("Ti sei spostato in Foresta"));
        assertTrue(testo.contains("Hai raccolto: Frutti rossi"));
        assertTrue(testo.contains("Partita terminata"));
        assertTrue(gestore.getGiocatoreCorrente().getInventario().contiene("Frutti rossi"));
    }

    @Test
    void modalitaNonValidaVieneRichiesta() {
        String testo = gioca("7\n1\nMarco\nesci\n", new GameManager());
        assertTrue(testo.contains("Scelta non valida"));
        assertTrue(testo.contains("Partita terminata"));
    }

    @Test
    void cooperativaRifiutaRuoliSenzaIngegnereEPoiLiAccetta() {
        GameManager gestore = new GameManager();
        String testo = gioca("2\nMarco\nAnna\nMedico\nGeologo\nIngegnere\nMedico\nesci\n", gestore);

        assertTrue(testo.contains("Serve almeno un Ingegnere"));
        assertEquals(2, gestore.getGiocatori().size());
        assertEquals("Ingegnere", gestore.getGiocatori().get(0).getRuolo().getNome());
    }

    @Test
    void unComandoSbagliatoMostraUnErroreEIlGiocoContinua() {
        String testo = gioca("1\nMarco\nvola\nmuoviti\nesci\n", new GameManager());
        assertTrue(testo.contains("Comando non riconosciuto"));
        assertTrue(testo.contains("vuole un argomento"));
        assertTrue(testo.contains("Partita terminata"));
    }

    @Test
    void seLInputFinisceIlProgrammaTermina() {
        String testo = gioca("1\nMarco\n", new GameManager());
        assertTrue(testo.contains("A NEW RED WORLD"));
    }
}
