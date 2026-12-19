package redhorizon.logica;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InventoryTest {

    private Inventory inventario;

    @BeforeEach
    void prepara() {
        inventario = new Inventory();
    }

    @Test
    void ilNuovoInventarioEVuoto() {
        assertTrue(inventario.eVuoto());
        assertTrue(inventario.getOggetti().isEmpty());
    }

    @Test
    void aggiungiMetteLOggettoNellInventario() {
        inventario.aggiungi(new Item("Cristallo", "Un cristallo."));
        assertTrue(inventario.contiene("Cristallo"));
        assertEquals(1, inventario.getOggetti().size());
    }

    @Test
    void contieneIgnoraLeMaiuscole() {
        inventario.aggiungi(new Item("Cristallo", "Un cristallo."));
        assertTrue(inventario.contiene("cristallo"));
    }

    @Test
    void nonContieneUnOggettoMaiAggiunto() {
        assertFalse(inventario.contiene("Spada"));
    }

    @Test
    void trovaRestituisceLOggettoOppureNull() {
        Item cristallo = new Item("Cristallo", "Un cristallo.");
        inventario.aggiungi(cristallo);
        assertSame(cristallo, inventario.trova("Cristallo"));
        assertNull(inventario.trova("Spada"));
    }
}
