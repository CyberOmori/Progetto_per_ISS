package redhorizon.logica;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

/** User story 2: scelta della modalità (singola o cooperativa). */
class GameManagerModalitaTest {

    private GameManager gestore;

    @BeforeEach
    void prepara() {
        gestore = new GameManager();
    }

    @Test
    void modalitaSingolaHaUnSoloGiocatore() {
        gestore.avviaPartita(GameMode.SINGOLO);
        gestore.impostaGiocatori(Arrays.asList("Marco"), Arrays.asList("Ingegnere"));
        assertEquals(GameMode.SINGOLO, gestore.getModalita());
        assertEquals(1, gestore.getGiocatori().size());
    }

    @Test
    void modalitaCooperativaHaDueGiocatori() {
        gestore.avviaPartita(GameMode.COOPERATIVA);
        gestore.impostaGiocatori(Arrays.asList("Marco", "Anna"), Arrays.asList("Ingegnere", "Medico"));
        assertEquals(GameMode.COOPERATIVA, gestore.getModalita());
        assertEquals(2, gestore.getGiocatori().size());
    }

    @Test
    void iGiocatoriPartonoDallaNavicella() {
        gestore.avviaPartita(GameMode.COOPERATIVA);
        gestore.impostaGiocatori(Arrays.asList("Marco", "Anna"), Arrays.asList("Ingegnere", "Medico"));
        for (Player giocatore : gestore.getGiocatori()) {
            assertEquals("Navicella", giocatore.getZonaCorrente().getNome());
        }
    }

    @Test
    void modalitaNullLanciaEccezione() {
        assertThrows(IllegalArgumentException.class, () -> gestore.avviaPartita(null));
    }

    @Test
    void troppiGiocatoriInModalitaSingolaLanciaEccezione() {
        gestore.avviaPartita(GameMode.SINGOLO);
        assertThrows(IllegalArgumentException.class,
                () -> gestore.impostaGiocatori(Arrays.asList("Marco", "Anna"), Arrays.asList("Ingegnere", "Medico")));
    }

    @Test
    void unSoloGiocatoreInCooperativaLanciaEccezione() {
        gestore.avviaPartita(GameMode.COOPERATIVA);
        assertThrows(IllegalArgumentException.class,
                () -> gestore.impostaGiocatori(Arrays.asList("Marco"), Arrays.asList("Ingegnere")));
    }

    @Test
    void nomeVuotoLanciaEccezione() {
        gestore.avviaPartita(GameMode.SINGOLO);
        assertThrows(IllegalArgumentException.class,
                () -> gestore.impostaGiocatori(Arrays.asList("  "), Arrays.asList("Ingegnere")));
    }

    @Test
    void impostareIGiocatoriSenzaAvviareLanciaEccezione() {
        assertThrows(IllegalStateException.class,
                () -> gestore.impostaGiocatori(Arrays.asList("Marco"), Arrays.asList("Ingegnere")));
    }

    @Test
    void laPartitaParteSoloDopoAverImpostatoIGiocatori() {
        gestore.avviaPartita(GameMode.SINGOLO);
        assertFalse(gestore.partitaInCorso());
        gestore.impostaGiocatori(Arrays.asList("Marco"), Arrays.asList("Ingegnere"));
        assertTrue(gestore.partitaInCorso());
    }
}
