package redhorizon.presentazione;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import redhorizon.logica.Comando;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testiamo i vari casi per il CommandParser, cercando di prendere più "casi limiti" possibili.
 * I metodi dei test utilizzano nomi mnemonici e descrittivi cosi da rendere chiaro il caso specificoss
 */

class CommandParserTest {

    private CommandParser parser;

    @BeforeEach
    void prepara()
    {
        parser = new CommandParser();
    }

    @Test
    void muovitiConArgomento() {
        Comando comando = parser.interpreta("muoviti Foresta");
        assertEquals("muoviti", comando.getNome());
        assertEquals("Foresta", comando.getArgomento());
    }

    @Test
    void ilNomeDelComandoIgnoraLeMaiuscole()
    {
        assertEquals("muoviti", parser.interpreta("MUOVITI Foresta").getNome());
    }

    @Test
    void gliSpaziInPiuVengonoIgnorati()
    {
        Comando comando = parser.interpreta("   raccogli    Frutti rossi  ");
        assertEquals("raccogli", comando.getNome());
        assertEquals("Frutti rossi", comando.getArgomento());
    }

    @Test
    void lArgomentoPuoAvereUnNomeConPiuParole()
    {
        assertEquals("Razione di emergenza", parser.interpreta("raccogli Razione di emergenza").getArgomento());
    }

    @Test
    void esaminaSenzaArgomentoEValido()
    {
        Comando comando = parser.interpreta("esamina");
        assertEquals("esamina", comando.getNome());
        assertFalse(comando.haArgomento());
    }

    @Test
    void esaminaConArgomento() {
        assertTrue(parser.interpreta("esamina Cristallo").haArgomento());
    }

    @Test
    void esciEValido() {
        assertEquals("esci", parser.interpreta("esci").getNome());
    }

    @Test
    void comandoVuotoLanciaEccezione()
    {
        assertThrows(IllegalArgumentException.class, () -> parser.interpreta("   "));
        assertThrows(IllegalArgumentException.class, () -> parser.interpreta(null));
    }

    @Test
    void comandoSconosciutoLanciaEccezione()
    {
        IllegalArgumentException errore = assertThrows(IllegalArgumentException.class,
                () -> parser.interpreta("vola Foresta"));
        assertTrue(errore.getMessage().contains("Comando non riconosciuto"));
    }

    @Test
    void muovitiSenzaArgomentoLanciaEccezione()
    {
        IllegalArgumentException errore = assertThrows(IllegalArgumentException.class,
                () -> parser.interpreta("muoviti"));
        assertTrue(errore.getMessage().contains("vuole un argomento"));
    }

    @Test
    void raccogliSenzaArgomentoLanciaEccezione()
    {
        assertThrows(IllegalArgumentException.class, () -> parser.interpreta("raccogli"));
    }
}
