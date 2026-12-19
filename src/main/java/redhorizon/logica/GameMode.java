package redhorizon.logica;

/** Le due modalità di gioco: un giocatore solo oppure due giocatori in cooperativa. */
public enum GameMode {

    SINGOLO(1, "Giocatore singolo"),
    COOPERATIVA(2, "Cooperativa");

    private final int numeroGiocatori;
    private final String descrizione;

    GameMode(int numeroGiocatori, String descrizione) {
        this.numeroGiocatori = numeroGiocatori;
        this.descrizione = descrizione;
    }

    public int getNumeroGiocatori() {
        return numeroGiocatori;
    }

    public String getDescrizione() {
        return descrizione;
    }
}
