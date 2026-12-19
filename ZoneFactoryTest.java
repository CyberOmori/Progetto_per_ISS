package redhorizon.logica;

import org.junit.jupiter.api.Test;
import redhorizon.dati.ZoneData;

import static org.junit.jupiter.api.Assertions.*;

class ZoneFactoryTest {

    @Test
    void creaZonaConNomeEDescrizione() {
        ZoneData dati = DatiDiProva.treZone().get(1); // Foresta
        Zone zona = new ZoneFactory().creaZona(dati);
        assertEquals("Foresta", zona.getNome());
        assertEquals("Alberi rossi.", zona.getDescrizione());
    }

    @Test
    void creaZonaConGliOggettiIndicati() {
        ZoneData dati = DatiDiProva.treZone().get(1); // Foresta: Frutti e Radice
        Zone zona = new ZoneFactory().creaZona(dati);
        assertEquals(2, zona.getOggetti().size());
        assertNotNull(zona.trovaOggetto("Frutti"));
        assertEquals("Frutti dolci.", zona.trovaOggetto("Frutti").getDescrizione());
    }

    @Test
    void creaZonaSenzaOggetti() {
        ZoneData dati = DatiDiProva.treZone().get(2); // Cava
        Zone zona = new ZoneFactory().creaZona(dati);
        assertTrue(zona.getOggetti().isEmpty());
    }

    @Test
    void laFabbricaNonCreaICollegamenti() {
        Zone zona = new ZoneFactory().creaZona(DatiDiProva.treZone().get(1));
        assertTrue(zona.getZoneAdiacenti().isEmpty());
    }
}
