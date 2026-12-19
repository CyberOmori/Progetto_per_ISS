package redhorizon.logica;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import redhorizon.dati.ZoneData;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class WorldTest {

    private World mondo;
    private Player giocatore;

    @BeforeEach
    void prepara() {
        mondo = new World(DatiDiProva.treZone(), new ZoneFactory());
        giocatore = new Player("Marco", new Ingegnere(), mondo.getZonaIniziale());
    }

    @Test
    void ilMondoHaTreZone() {
        assertEquals(3, mondo.getZone().size());
    }

    @Test
    void laZonaInizialeELaNavicella() {
        assertEquals("Navicella", mondo.getZonaIniziale().getNome());
    }

    @Test
    void trovaZonaPerNomeIgnorandoLeMaiuscole() {
        assertEquals("Foresta", mondo.trovaZona("foresta").getNome());
    }

    @Test
    void trovaZonaInesistenteRestituisceNull() {
        assertNull(mondo.trovaZona("Oceano"));
    }

    @Test
    void siPuoAndareDallaNavicellaAllaForesta() {
        assertTrue(mondo.sposta(giocatore, "Foresta"));
        assertEquals("Foresta", giocatore.getZonaCorrente().getNome());
    }

    @Test
    void dallaForestaSiPuoAndareAllaCavaEAllaNavicella() {
        mondo.sposta(giocatore, "Foresta");
        assertTrue(mondo.sposta(giocatore, "Cava"));
        assertTrue(mondo.sposta(giocatore, "Foresta"));
        assertTrue(mondo.sposta(giocatore, "Navicella"));
    }

    @Test
    void dallaNavicellaNonSiVaDirettamenteAllaCava() {
        assertFalse(mondo.sposta(giocatore, "Cava"));
        assertEquals("Navicella", giocatore.getZonaCorrente().getNome());
    }

    @Test
    void zonaInesistenteNonSposta() {
        assertFalse(mondo.sposta(giocatore, "Oceano"));
        assertEquals("Navicella", giocatore.getZonaCorrente().getNome());
    }

    @Test
    void collegamentoAUnaZonaCheNonEsisteLanciaEccezione() {
        List<ZoneData> datiSbagliati = Arrays.asList(
                new ZoneData("Navicella", "Il relitto.", Arrays.asList("Luna"), Arrays.asList()));
        assertThrows(IllegalArgumentException.class, () -> new World(datiSbagliati, new ZoneFactory()));
    }
}
