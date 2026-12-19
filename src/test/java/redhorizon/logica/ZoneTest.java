package redhorizon.logica;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ZoneTest {

    private Zone foresta;
    private Zone cava;

    @BeforeEach
    void prepara() {
        foresta = new Zone("Foresta", "Alberi rossi.");
        cava = new Zone("Cava", "Roccia e buio.");
        foresta.aggiungiCollegamento(cava);
    }

    @Test
    void zonaCollegataEAdiacente() {
        assertTrue(foresta.eAdiacente(cava));
    }

    @Test
    void ilCollegamentoVaSoloInUnaDirezione() {
        assertFalse(cava.eAdiacente(foresta));
    }

    @Test
    void trovaOggettoSenzaTogliereloDallaZona() {
        foresta.aggiungiOggetto(new Item("Frutti", "Frutti dolci."));
        assertNotNull(foresta.trovaOggetto("Frutti"));
        assertEquals(1, foresta.getOggetti().size());
    }

    @Test
    void trovaOggettoIgnorandoLeMaiuscole() {
        foresta.aggiungiOggetto(new Item("Frutti Rossi", "Frutti dolci."));
        assertNotNull(foresta.trovaOggetto("frutti rossi"));
    }

    @Test
    void rimuoviOggettoLoTogliDallaZona() {
        foresta.aggiungiOggetto(new Item("Frutti", "Frutti dolci."));
        Item tolto = foresta.rimuoviOggetto("Frutti");
        assertEquals("Frutti", tolto.getNome());
        assertTrue(foresta.getOggetti().isEmpty());
    }

    @Test
    void rimuoviOggettoCheNonCERestituisceNull() {
        assertNull(foresta.rimuoviOggetto("Spada"));
    }
}
