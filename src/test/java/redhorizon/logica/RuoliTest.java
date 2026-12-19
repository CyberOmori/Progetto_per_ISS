package redhorizon.logica;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

/** User story 3: scelta del ruolo e regole sull'Ingegnere. */
class RuoliTest {

    private GameManager gestore;

    @BeforeEach
    void prepara() {
        gestore = new GameManager();
    }

    @Test
    void ciSonoQuattroRuoliDisponibili() {
        assertEquals(4, GameManager.getNomiRuoli().size());
        assertTrue(GameManager.getNomiRuoli().contains("Ingegnere"));
    }

    @Test
    void inSingoloIlRuoloIngegnereEAccettato() {
        gestore.avviaPartita(GameMode.SINGOLO);
        gestore.impostaGiocatori(Arrays.asList("Marco"), Arrays.asList("Ingegnere"));
        assertEquals("Ingegnere", gestore.getGiocatoreCorrente().getRuolo().getNome());
    }

    @Test
    void inSingoloUnRuoloDiversoDaIngegnereERifiutato() {
        gestore.avviaPartita(GameMode.SINGOLO);
        assertThrows(IllegalArgumentException.class,
                () -> gestore.impostaGiocatori(Arrays.asList("Marco"), Arrays.asList("Medico")));
    }

    @Test
    void inCooperativaCeAlmenoUnIngegnereEAccettato() {
        gestore.avviaPartita(GameMode.COOPERATIVA);
        gestore.impostaGiocatori(Arrays.asList("Marco", "Anna"), Arrays.asList("Geologo", "Ingegnere"));
        assertEquals("Geologo", gestore.getGiocatori().get(0).getRuolo().getNome());
        assertEquals("Ingegnere", gestore.getGiocatori().get(1).getRuolo().getNome());
    }

    @Test
    void inCooperativaSenzaIngegnereLaSceltaERifiutata() {
        gestore.avviaPartita(GameMode.COOPERATIVA);
        assertThrows(IllegalArgumentException.class,
                () -> gestore.impostaGiocatori(Arrays.asList("Marco", "Anna"), Arrays.asList("Medico", "Geologo")));
    }

    @Test
    void dopoUnaSceltaRifiutataLaPartitaNonParte() {
        gestore.avviaPartita(GameMode.COOPERATIVA);
        try {
            gestore.impostaGiocatori(Arrays.asList("Marco", "Anna"), Arrays.asList("Medico", "Geologo"));
        } catch (IllegalArgumentException atteso) {
            // è quello che ci aspettiamo
        }
        assertFalse(gestore.partitaInCorso());
        assertTrue(gestore.getGiocatori().isEmpty());
    }

    @Test
    void ruoloInesistenteERifiutato() {
        gestore.avviaPartita(GameMode.SINGOLO);
        assertThrows(IllegalArgumentException.class,
                () -> gestore.impostaGiocatori(Arrays.asList("Marco"), Arrays.asList("Mago")));
    }

    @Test
    void ilNomeDelRuoloIgnoraLeMaiuscole() {
        gestore.avviaPartita(GameMode.SINGOLO);
        gestore.impostaGiocatori(Arrays.asList("Marco"), Arrays.asList("ingegnere"));
        assertEquals("Ingegnere", gestore.getGiocatoreCorrente().getRuolo().getNome());
    }
}
