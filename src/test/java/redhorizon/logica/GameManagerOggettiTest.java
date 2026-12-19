package redhorizon.logica;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

/** User story 4: comandi "esamina" e "raccogli" per gli oggetti. */
class GameManagerOggettiTest {

    private GameManager gestore;

    @BeforeEach
    void prepara() {
        gestore = new GameManager();
        gestore.avviaPartita(GameMode.SINGOLO);
        gestore.impostaGiocatori(Arrays.asList("Marco"), Arrays.asList("Ingegnere"));
    }

    private Player giocatore() {
        return gestore.getGiocatoreCorrente();
    }

    @Test
    void esaminaUnOggettoPresenteMostraLaDescrizione() {
        String risposta = gestore.eseguiComando(new Comando("esamina", "Razione di emergenza"));
        assertTrue(risposta.contains("Una razione sigillata"));
    }

    @Test
    void esaminaUnOggettoCheNonCEMostraUnMessaggio() {
        String risposta = gestore.eseguiComando(new Comando("esamina", "Spada"));
        assertTrue(risposta.contains("Non vedi nessun oggetto"));
    }

    @Test
    void laDescrizioneDellaZonaElencaGliOggettiPresenti() {
        String risposta = gestore.eseguiComando(new Comando("esamina", ""));
        assertTrue(risposta.contains("Cassetta degli attrezzi"));
        assertTrue(risposta.contains("Razione di emergenza"));
    }

    @Test
    void raccogliMetteLOggettoNellInventario() {
        String risposta = gestore.eseguiComando(new Comando("raccogli", "Razione di emergenza"));
        assertTrue(risposta.contains("Hai raccolto"));
        assertTrue(giocatore().getInventario().contiene("Razione di emergenza"));
    }

    @Test
    void raccogliTogliLOggettoDallaZona() {
        gestore.eseguiComando(new Comando("raccogli", "Razione di emergenza"));
        assertNull(giocatore().getZonaCorrente().trovaOggetto("Razione di emergenza"));
    }

    @Test
    void sePrimaCeraUnOggettoPoiNonSiPuoRaccogliereDueVolte() {
        gestore.eseguiComando(new Comando("raccogli", "Razione di emergenza"));
        String risposta = gestore.eseguiComando(new Comando("raccogli", "Razione di emergenza"));
        assertTrue(risposta.contains("non c'è nessun oggetto"));
        assertEquals(1, giocatore().getInventario().getOggetti().size());
    }

    @Test
    void raccogliUnOggettoCheNonCEMostraUnMessaggio() {
        String risposta = gestore.eseguiComando(new Comando("raccogli", "Spada"));
        assertTrue(risposta.contains("non c'è nessun oggetto"));
        assertTrue(giocatore().getInventario().eVuoto());
    }

    @Test
    void nonSiPuoRaccoglierePerOggettiDiUnAltraZona() {
        String risposta = gestore.eseguiComando(new Comando("raccogli", "Cristallo")); // è nella Cava
        assertTrue(risposta.contains("non c'è nessun oggetto"));
    }

    @Test
    void esaminaUnOggettoGiaRaccoltoLoTrovaNellInventario() {
        gestore.eseguiComando(new Comando("raccogli", "Razione di emergenza"));
        String risposta = gestore.eseguiComando(new Comando("esamina", "Razione di emergenza"));
        assertTrue(risposta.contains("Una razione sigillata"));
    }

    @Test
    void ilNomeDellOggettoIgnoraLeMaiuscole() {
        gestore.eseguiComando(new Comando("raccogli", "razione di emergenza"));
        assertTrue(giocatore().getInventario().contiene("Razione di emergenza"));
    }

    @Test
    void raccogliInUnaNuovaZonaFunziona() {
        gestore.eseguiComando(new Comando("muoviti", "Foresta"));
        gestore.eseguiComando(new Comando("raccogli", "Frutti rossi"));
        assertTrue(giocatore().getInventario().contiene("Frutti rossi"));
    }
}
