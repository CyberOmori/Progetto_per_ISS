package redhorizon.logica;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RoleTest {

    @Test
    void iQuattroRuoliHannoIlLoroNome() {
        assertEquals("Ingegnere", new Ingegnere().getNome());
        assertEquals("Esploratore", new Esploratore().getNome());
        assertEquals("Medico", new Medico().getNome());
        assertEquals("Geologo", new Geologo().getNome());
    }

    @Test
    void ogniRuoloEUnRole() {
        Role[] ruoli = {new Ingegnere(), new Esploratore(), new Medico(), new Geologo()};
        for (Role ruolo : ruoli) {
            assertNotNull(ruolo.getNome());
        }
    }
}
