package redhorizon.logica;

/** Un oggetto che si può trovare in una zona, esaminare e raccogliere. */
public class Item {

    private final String nome;
    private final String descrizione;

    public Item(String nome, String descrizione) {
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
