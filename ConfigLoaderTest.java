package redhorizon.dati;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ConfigLoaderTest {

    private ConfigLoader caricatore;

    @BeforeEach
    void prepara() {
        caricatore = new ConfigLoader();
    }

    @Test
    void caricaTreZone() {
        List<ZoneData> zone = caricatore.caricaZone("zone.json");
        assertEquals(3, zone.size());
    }

    @Test
    void laPrimaZonaELaNavicellaCollegataAllaForesta() {
        ZoneData navicella = caricatore.caricaZone("zone.json").get(0);
        assertEquals("Navicella", navicella.getNome());
        assertTrue(navicella.getCollegamenti().contains("Foresta"));
        assertFalse(navicella.getCollegamenti().contains("Cava"));
    }

    @Test
    void leZoneHannoDescrizioneEOggetti() {
        for (ZoneData zona : caricatore.caricaZone("zone.json")) {
            assertFalse(zona.getDescrizione().isEmpty());
            assertFalse(zona.getOggetti().isEmpty());
        }
    }

    @Test
    void gliOggettiHannoNomeEDescrizione() {
        OggettoData oggetto = caricatore.caricaZone("zone.json").get(0).getOggetti().get(0);
        assertNotNull(oggetto.getNome());
        assertNotNull(oggetto.getDescrizione());
    }

    @Test
    void fileInesistenteLanciaEccezione() {
        assertThrows(IllegalArgumentException.class, () -> caricatore.caricaZone("non_esiste.json"));
    }

    @Test
    void fileNonValidoLanciaEccezione() {
        assertThrows(IllegalArgumentException.class, () -> caricatore.caricaZone("zone_non_valido.json"));
    }
}
