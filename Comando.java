package redhorizon.logica;

/**
 * Un comando scritto dal giocatore viene diviso in "nome" e "argomento".
 * Esempio: "muoviti foresta" diventa nome = "muoviti" e argomento = "Foresta".
 * Se il comando non ha argomento (per esempio "esci"), l'argomento è automaticamente una stringa vuota.
 */

public class Comando {

    private final String nome;
    private final String argomento;

    public Comando(String nome, String argomento) {
        this.nome = nome;
        this.argomento = (argomento == null) ? "" : argomento;
    }

    public String getNome() {
        return nome;
    }

    public String getArgomento() {
        return argomento;
    }

    public boolean haArgomento() {
        return !argomento.isEmpty();
    }
}
