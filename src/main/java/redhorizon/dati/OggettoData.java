package redhorizon.dati;

/**
 * Dati grezzi di un oggetto, così come sono scritti nel file JSON.
 * Il livello Dati non conosce le classi della logica: qui ci sono solo testi.
 */
public class OggettoData {

    private final String nome;
    private final String descrizione;

    public OggettoData(String nome, String descrizione) {
        this.nome = nome;
        this.descrizione = descrizione;
    }

    public String getNome() {
        return nome;
    }

    public String getDescrizione() {
        return descrizione;
    }
}
