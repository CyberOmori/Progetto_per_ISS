package redhorizon.logica;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

/** User story 1: movimento tra le zone con il comando "muoviti". */
class GameManagerMovimentoTest {

    private GameManager gestore;

    @BeforeEach
    void prepara() {
        gestore = new GameManager();
        gestore.avviaPartita(GameMode.SINGOLO);
        gestore.impostaGiocatori(Arrays.asList("Marco"), Arrays.asList("Ingegnere"));
    }

    private String zonaDelGiocatore() {
        return gestore.getGiocatoreCorrente().getZonaCorrente().getNome();
    }

    @Test
    void siIniziaNellaNavicella() {
        assertEquals("Navicella", zonaDelGiocatore());
    }

    @Test
    void muovitiVersoUnaZonaCollegataFunziona() {
        String risposta = gestore.eseguiComando(new Comando("muoviti", "Foresta"));
        assertEquals("Foresta", zonaDelGiocatore());
        assertTrue(risposta.contains("Ti sei spostato in Foresta"));
    }

    @Test
    void dopoLoSpostamentoSiVedeLaDescrizioneDellaNuovaZona() {
        String risposta = gestore.eseguiComando(new Comando("muoviti", "Foresta"));
        assertTrue(risposta.contains("foglie rosso scuro"));
    }

    @Test
    void siPuoArrivareAllaCavaPassandoDallaForesta() {
        gestore.eseguiComando(new Comando("muoviti", "Foresta"));
        gestore.eseguiComando(new Comando("muoviti", "Cava"));
        assertEquals("Cava", zonaDelGiocatore());
    }

    @Test
    void dallaNavicellaNonSiVaDirettamenteAllaCava() {
        String risposta = gestore.eseguiComando(new Comando("muoviti", "Cava"));
        assertEquals("Navicella", zonaDelGiocatore());
        assertTrue(risposta.contains("non puoi andare direttamente"));
    }

    @Test
    void zonaInesistenteMostraUnMessaggio() {
        String risposta = gestore.eseguiComando(new Comando("muoviti", "Oceano"));
        assertEquals("Navicella", zonaDelGiocatore());
        assertTrue(risposta.contains("non esiste"));
    }

    @Test
    void muovitiNellaZonaDoveSiEGiaMostraUnMessaggio() {
        String risposta = gestore.eseguiComando(new Comando("muoviti", "Navicella"));
        assertTrue(risposta.contains("Sei già in Navicella"));
    }

    @Test
    void ilNomeDellaZonaIgnoraLeMaiuscole() {
        gestore.eseguiComando(new Comando("muoviti", "foresta"));
        assertEquals("Foresta", zonaDelGiocatore());
    }

    @Test
    void esaminaSenzaArgomentoDescriveLaZonaCorrente() {
        String risposta = gestore.eseguiComando(new Comando("esamina", ""));
        assertTrue(risposta.contains("Navicella"));
        assertTrue(risposta.contains("Zone raggiungibili: Foresta"));
    }

    @Test
    void esciTerminaLaPartita() {
        gestore.eseguiComando(new Comando("esci", ""));
        assertFalse(gestore.partitaInCorso());
    }
}
