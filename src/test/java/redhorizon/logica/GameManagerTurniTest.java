package redhorizon.logica;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

/** In cooperativa i due giocatori si alternano dopo ogni azione riuscita. */
class GameManagerTurniTest {

    private GameManager gestore;

    @BeforeEach
    void prepara() {
        gestore = new GameManager();
        gestore.avviaPartita(GameMode.COOPERATIVA);
        gestore.impostaGiocatori(Arrays.asList("Marco", "Anna"), Arrays.asList("Ingegnere", "Medico"));
    }

    @Test
    void iniziaIlPrimoGiocatore() {
        assertEquals("Marco", gestore.getGiocatoreCorrente().getNome());
    }

    @Test
    void dopoUnoSpostamentoRiuscitoToccaAlSecondo() {
        gestore.eseguiComando(new Comando("muoviti", "Foresta"));
        assertEquals("Anna", gestore.getGiocatoreCorrente().getNome());
    }

    @Test
    void dopoUnaRaccoltaRiuscitaToccaAlSecondo() {
        gestore.eseguiComando(new Comando("raccogli", "Razione di emergenza"));
        assertEquals("Anna", gestore.getGiocatoreCorrente().getNome());
    }

    @Test
    void dopoIlSecondoTornaIlPrimo() {
        gestore.eseguiComando(new Comando("muoviti", "Foresta"));
        gestore.eseguiComando(new Comando("raccogli", "Razione di emergenza"));
        assertEquals("Marco", gestore.getGiocatoreCorrente().getNome());
    }

    @Test
    void unComandoSbagliatoNonFaPassareIlTurno() {
        gestore.eseguiComando(new Comando("muoviti", "Cava")); // non collegata
        assertEquals("Marco", gestore.getGiocatoreCorrente().getNome());
    }

    @Test
    void esaminaNonFaPassareIlTurno() {
        gestore.eseguiComando(new Comando("esamina", ""));
        assertEquals("Marco", gestore.getGiocatoreCorrente().getNome());
    }

    @Test
    void ognunoHaLaSuaZonaELoSuoInventario() {
        gestore.eseguiComando(new Comando("muoviti", "Foresta")); // Marco va nella Foresta
        assertEquals("Foresta", gestore.getGiocatori().get(0).getZonaCorrente().getNome());
        assertEquals("Navicella", gestore.getGiocatori().get(1).getZonaCorrente().getNome());
        gestore.eseguiComando(new Comando("raccogli", "Razione di emergenza")); // Anna raccoglie
        assertTrue(gestore.getGiocatori().get(1).getInventario().contiene("Razione di emergenza"));
        assertTrue(gestore.getGiocatori().get(0).getInventario().eVuoto());
    }
}
