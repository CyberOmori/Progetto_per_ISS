package redhorizon.logica;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** L'inventario di un giocatore: gli oggetti che ha raccolto. */
public class Inventory {

    private final List<Item> oggetti = new ArrayList<>();

    public void aggiungi(Item oggetto) {
        oggetti.add(oggetto);
    }

    /** Controlla se c'è un oggetto con quel nome (maiuscole e minuscole non contano). */
    public boolean contiene(String nome) {
        return trova(nome) != null;
    }

    /** Restituisce l'oggetto con quel nome, oppure null se non c'è. */
    public Item trova(String nome) {
        for (Item oggetto : oggetti) {
            if (oggetto.getNome().equalsIgnoreCase(nome)) {
                return oggetto;
            }
        }
        return null;
    }

    /** La lista degli oggetti, in sola lettura. */
    public List<Item> getOggetti() {
        return Collections.unmodifiableList(oggetti);
    }

    public boolean eVuoto() {
        return oggetti.isEmpty();
    }
}
