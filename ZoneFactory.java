package redhorizon.logica;

import redhorizon.dati.OggettoData;
import redhorizon.dati.ZoneData;

/**
 * PATTERN FACTORY METHOD: la creazione delle zone è in un posto solo.
 * Prende i dati grezzi letti dal JSON (ZoneData) e crea la Zone con i suoi oggetti.
 * I collegamenti con le altre zone li crea il World, perché servono tutte le zone già pronte.
 */
public class ZoneFactory {

    public Zone creaZona(ZoneData dati) {
        Zone zona = new Zone(dati.getNome(), dati.getDescrizione());
        for (OggettoData datiOggetto : dati.getOggetti()) {
            zona.aggiungiOggetto(new Item(datiOggetto.getNome(), datiOggetto.getDescrizione()));
        }
        return zona;
    }
}
