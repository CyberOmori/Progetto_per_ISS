package redhorizon.logica;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Una zona del pianeta (Navicella, Foresta, Cava): ha una descrizione, dei collegamenti e degli oggetti. */
public class Zone {

    private final String nome;
    private final String descrizione;
    private final List<Zone> zoneAdiacenti = new ArrayList<>();
    private final List<Item> oggetti = new ArrayList<>();

    public Zone(String nome, String descrizione) {
        this.nome = nome;
        this.descrizione = descrizione;
    }

    public String getNome() {
        return nome;
    }

    public String getDescrizione() {
        return descrizione;
    }

    /** Collega questa zona a un'altra (da qui si può andare nell'altra). */
    public void aggiungiCollegamento(Zone altraZona) {
        zoneAdiacenti.add(altraZona);
    }

    /** Vero se da questa zona si può andare direttamente nella zona indicata. */
    public boolean eAdiacente(Zone zona) {
        return zoneAdiacenti.contains(zona);
    }

    public List<Zone> getZoneAdiacenti() {
        return Collections.unmodifiableList(zoneAdiacenti);
    }

    public void aggiungiOggetto(Item oggetto) {
        oggetti.add(oggetto);
    }

    /** Restituisce l'oggetto con quel nome senza toglierlo dalla zona, oppure null. */
    public Item trovaOggetto(String nomeOggetto) {
        for (Item oggetto : oggetti) {
            if (oggetto.getNome().equalsIgnoreCase(nomeOggetto)) {
                return oggetto;
            }
        }
        return null;
    }

    /** Toglie l'oggetto dalla zona e lo restituisce; se non c'è restituisce null. */
    public Item rimuoviOggetto(String nomeOggetto) {
        Item oggetto = trovaOggetto(nomeOggetto);
        if (oggetto != null) {
            oggetti.remove(oggetto);
        }
        return oggetto;
    }

    /** Gli oggetti presenti nella zona, in sola lettura. */
    public List<Item> getOggetti() {
        return Collections.unmodifiableList(oggetti);
    }
}
