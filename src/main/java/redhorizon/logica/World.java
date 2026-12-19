package redhorizon.logica;

import redhorizon.dati.ZoneData;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Il mondo di gioco: contiene le zone e sa spostare i giocatori da una zona all'altra. */
public class World {

    private final List<Zone> zone = new ArrayList<>();

    /**
     * Crea tutte le zone con la fabbrica e poi le collega tra loro
     * usando i nomi scritti nei dati.
     */
    public World(List<ZoneData> datiZone, ZoneFactory fabbrica) {
        // 1) creo tutte le zone
        for (ZoneData dati : datiZone) {
            zone.add(fabbrica.creaZona(dati));
        }
        // 2) collego le zone usando i nomi
        for (ZoneData dati : datiZone) {
            Zone zonaDiPartenza = trovaZona(dati.getNome());
            for (String nomeCollegato : dati.getCollegamenti()) {
                Zone zonaCollegata = trovaZona(nomeCollegato);
                if (zonaCollegata == null) {
                    throw new IllegalArgumentException("La zona " + dati.getNome()
                            + " è collegata a una zona che non esiste: " + nomeCollegato);
                }
                zonaDiPartenza.aggiungiCollegamento(zonaCollegata);
            }
        }
    }

    /** Cerca una zona per nome (maiuscole e minuscole non contano). Restituisce null se non esiste. */
    public Zone trovaZona(String nome) {
        for (Zone zona : zone) {
            if (zona.getNome().equalsIgnoreCase(nome)) {
                return zona;
            }
        }
        return null;
    }

    /** La zona dove iniziano i giocatori: la prima del file (la Navicella). */
    public Zone getZonaIniziale() {
        return zone.get(0);
    }

    public List<Zone> getZone() {
        return Collections.unmodifiableList(zone);
    }

    /**
     * Sposta il giocatore nella zona indicata.
     *
     * @return true se lo spostamento è riuscito; false se la zona non esiste
     *         oppure non è collegata a quella dove si trova il giocatore
     */
    public boolean sposta(Player giocatore, String nomeZona) {
        Zone destinazione = trovaZona(nomeZona);
        if (destinazione == null) {
            return false;
        }
        if (!giocatore.getZonaCorrente().eAdiacente(destinazione)) {
            return false;
        }
        giocatore.setZonaCorrente(destinazione);
        return true;
    }
}
