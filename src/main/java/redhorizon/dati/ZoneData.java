package redhorizon.dati;

import java.util.ArrayList;
import java.util.List;

/**
 * Dati grezzi di una zona, così come sono scritti nel file JSON:
 * nome, descrizione, nomi delle zone collegate e oggetti presenti.
 */
public class ZoneData {

    private final String nome;
    private final String descrizione;
    private final List<String> collegamenti;
    private final List<OggettoData> oggetti;

    public ZoneData(String nome, String descrizione, List<String> collegamenti, List<OggettoData> oggetti) {
        this.nome = nome;
        this.descrizione = descrizione;
        this.collegamenti = collegamenti;
        this.oggetti = oggetti;
    }

    public String getNome() {
        return nome;
    }

    public String getDescrizione() {
        return descrizione;
    }

    /** Se nel JSON manca la lista, restituiamo una lista vuota invece di null. */
    public List<String> getCollegamenti() {
        return collegamenti == null ? new ArrayList<>() : collegamenti;
    }

    public List<OggettoData> getOggetti() {
        return oggetti == null ? new ArrayList<>() : oggetti;
    }
}
