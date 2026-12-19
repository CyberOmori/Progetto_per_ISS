package redhorizon.logica;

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
