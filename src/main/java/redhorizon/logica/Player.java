package redhorizon.logica;

/** Un giocatore: ha un nome, un ruolo, una zona in cui si trova e un inventario. */
public class Player {

    private final String nome;
    private final Role ruolo;
    private final Inventory inventario = new Inventory();
    private Zone zonaCorrente;

    public Player(String nome, Role ruolo, Zone zonaIniziale) {
        this.nome = nome;
        this.ruolo = ruolo;
        this.zonaCorrente = zonaIniziale;
    }

    public String getNome() {
        return nome;
    }

    public Role getRuolo() {
        return ruolo;
    }

    public Inventory getInventario() {
        return inventario;
    }

    public Zone getZonaCorrente() {
        return zonaCorrente;
    }

    public void setZonaCorrente(Zone zona) {
        this.zonaCorrente = zona;
    }

    /** Mette l'oggetto nell'inventario del giocatore. */
    public void raccogli(Item oggetto) {
        inventario.aggiungi(oggetto);
    }
}
