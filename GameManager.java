package redhorizon.logica;

import redhorizon.dati.ConfigLoader;
import redhorizon.dati.ZoneData;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * PATTERN FACADE: è l'unico punto di accesso alla logica di gioco.
 * La presentazione (ConsoleView, Main) parla solo con il GameManager
 * e non conosce World, Zone, Player e le altre classi.
 *
 * Importante: eseguiComando restituisce il TESTO della risposta,
 * così la logica non ha bisogno di conoscere la ConsoleView.
 */
public class GameManager {

    public static final String FILE_ZONE = "zone.json";

    private final ConfigLoader caricatoreConfigurazione = new ConfigLoader();
    private final List<Player> giocatori = new ArrayList<>();
    private GameMode modalita;
    private World mondo;
    private int indiceGiocatoreCorrente;
    private boolean partitaInCorso;

    // ------------------------------------------------------------------
    // Avvio della partita
    // ------------------------------------------------------------------

    /** Sceglie la modalità e prepara il mondo leggendo le zone dal file JSON. */
    public void avviaPartita(GameMode modalitaScelta) {
        if (modalitaScelta == null) {
            throw new IllegalArgumentException("Devi scegliere una modalità di gioco.");
        }
        List<ZoneData> datiZone = caricatoreConfigurazione.caricaZone(FILE_ZONE);
        this.mondo = new World(datiZone, new ZoneFactory());
        this.modalita = modalitaScelta;
        this.giocatori.clear();
        this.indiceGiocatoreCorrente = 0;
        this.partitaInCorso = false;
    }

    /** I nomi dei ruoli tra cui scegliere. */
    public static List<String> getNomiRuoli() {
        List<String> nomi = new ArrayList<>();
        nomi.add("Ingegnere");
        nomi.add("Esploratore");
        nomi.add("Medico");
        nomi.add("Geologo");
        return nomi;
    }

    /**
     * Crea i giocatori con il loro ruolo e controlla le regole di scelta:
     * - il numero di giocatori deve essere quello della modalità (1 o 2);
     * - il nome non può essere vuoto;
     * - il ruolo deve esistere;
     * - nella squadra ci deve essere almeno un Ingegnere
     *   (in modalità singola l'unico giocatore è per forza l'Ingegnere).
     * Se qualcosa non va lancia IllegalArgumentException con il messaggio da mostrare.
     */
    public void impostaGiocatori(List<String> nomi, List<String> nomiRuoli) {
        if (mondo == null) {
            throw new IllegalStateException("Prima devi avviare la partita con avviaPartita().");
        }
        if (nomi.size() != modalita.getNumeroGiocatori() || nomiRuoli.size() != nomi.size()) {
            throw new IllegalArgumentException("In modalità " + modalita.getDescrizione()
                    + " servono " + modalita.getNumeroGiocatori() + " giocatori.");
        }

        List<Player> nuoviGiocatori = new ArrayList<>();
        boolean ciEUnIngegnere = false;
        for (int i = 0; i < nomi.size(); i++) {
            String nome = nomi.get(i);
            if (nome == null || nome.trim().isEmpty()) {
                throw new IllegalArgumentException("Il nome del giocatore non può essere vuoto.");
            }
            Role ruolo = creaRuolo(nomiRuoli.get(i));
            if (ruolo instanceof Ingegnere) {
                ciEUnIngegnere = true;
            }
            nuoviGiocatori.add(new Player(nome.trim(), ruolo, mondo.getZonaIniziale()));
        }
        if (!ciEUnIngegnere) {
            throw new IllegalArgumentException("Serve almeno un Ingegnere nella squadra.");
        }

        giocatori.clear();
        giocatori.addAll(nuoviGiocatori);
        indiceGiocatoreCorrente = 0;
        partitaInCorso = true;
    }

    private static Role creaRuolo(String nomeRuolo) {
        if ("Ingegnere".equalsIgnoreCase(nomeRuolo)) {
            return new Ingegnere();
        }
        if ("Esploratore".equalsIgnoreCase(nomeRuolo)) {
            return new Esploratore();
        }
        if ("Medico".equalsIgnoreCase(nomeRuolo)) {
            return new Medico();
        }
        if ("Geologo".equalsIgnoreCase(nomeRuolo)) {
            return new Geologo();
        }
        throw new IllegalArgumentException("Il ruolo \"" + nomeRuolo + "\" non esiste. Ruoli disponibili: "
                + String.join(", ", getNomiRuoli()) + ".");
    }

    // ------------------------------------------------------------------
    // Esecuzione dei comandi
    // ------------------------------------------------------------------

    /**
     * Esegue un comando del giocatore di turno e restituisce il testo da mostrare.
     * In cooperativa il turno passa all'altro giocatore solo dopo
     * un'azione riuscita (muoviti o raccogli).
     */
    public String eseguiComando(Comando comando) {
        if (!partitaInCorso) {
            return "La partita non è in corso.";
        }

        Player giocatore = getGiocatoreCorrente();
        String risposta;
        boolean azioneRiuscita = false;

        if (comando.getNome().equals("muoviti")) {
            risposta = muoviti(giocatore, comando.getArgomento());
            azioneRiuscita = risposta.startsWith("Ti sei spostato");
        } else if (comando.getNome().equals("esamina")) {
            risposta = esamina(giocatore, comando.getArgomento());
        } else if (comando.getNome().equals("raccogli")) {
            risposta = raccogli(giocatore, comando.getArgomento());
            azioneRiuscita = risposta.startsWith("Hai raccolto");
        } else if (comando.getNome().equals("esci")) {
            partitaInCorso = false;
            risposta = "Partita terminata. Alla prossima!";
        } else {
            risposta = "Comando non riconosciuto: " + comando.getNome();
        }

        if (azioneRiuscita && giocatori.size() > 1) {
            indiceGiocatoreCorrente = (indiceGiocatoreCorrente + 1) % giocatori.size();
        }
        return risposta;
    }

    private String muoviti(Player giocatore, String nomeZona) {
        Zone destinazione = mondo.trovaZona(nomeZona);
        if (destinazione == null) {
            return "La zona \"" + nomeZona + "\" non esiste.";
        }
        if (destinazione == giocatore.getZonaCorrente()) {
            return "Sei già in " + destinazione.getNome() + ".";
        }
        if (!mondo.sposta(giocatore, nomeZona)) {
            return "Da " + giocatore.getZonaCorrente().getNome() + " non puoi andare direttamente in "
                    + destinazione.getNome() + ".";
        }
        return "Ti sei spostato in " + destinazione.getNome() + ".\n" + descriviZona(destinazione);
    }

    private String esamina(Player giocatore, String nomeOggetto) {
        Zone zona = giocatore.getZonaCorrente();

        // "esamina" senza argomento: descrive la zona in cui ci si trova
        if (nomeOggetto.isEmpty()) {
            return descriviZona(zona);
        }

        // "esamina <oggetto>": cerco prima nella zona, poi nell'inventario
        Item oggetto = zona.trovaOggetto(nomeOggetto);
        if (oggetto == null) {
            oggetto = giocatore.getInventario().trova(nomeOggetto);
        }
        if (oggetto == null) {
            return "Non vedi nessun oggetto chiamato \"" + nomeOggetto + "\".";
        }
        return oggetto.getNome() + ": " + oggetto.getDescrizione();
    }

    private String raccogli(Player giocatore, String nomeOggetto) {
        Item oggetto = giocatore.getZonaCorrente().rimuoviOggetto(nomeOggetto);
        if (oggetto == null) {
            return "Qui non c'è nessun oggetto chiamato \"" + nomeOggetto + "\".";
        }
        giocatore.raccogli(oggetto);
        return "Hai raccolto: " + oggetto.getNome() + ".";
    }

    /** Testo con descrizione, oggetti presenti e zone raggiungibili. */
    private String descriviZona(Zone zona) {
        List<String> nomiOggetti = new ArrayList<>();
        for (Item oggetto : zona.getOggetti()) {
            nomiOggetti.add(oggetto.getNome());
        }
        List<String> nomiZone = new ArrayList<>();
        for (Zone vicina : zona.getZoneAdiacenti()) {
            nomiZone.add(vicina.getNome());
        }

        StringBuilder testo = new StringBuilder();
        testo.append(zona.getNome()).append(": ").append(zona.getDescrizione());
        if (nomiOggetti.isEmpty()) {
            testo.append("\nNon ci sono oggetti qui.");
        } else {
            testo.append("\nOggetti presenti: ").append(String.join(", ", nomiOggetti)).append(".");
        }
        testo.append("\nZone raggiungibili: ").append(String.join(", ", nomiZone)).append(".");
        return testo.toString();
    }

    // ------------------------------------------------------------------
    // Informazioni sulla partita
    // ------------------------------------------------------------------

    public boolean partitaInCorso() {
        return partitaInCorso;
    }

    public GameMode getModalita() {
        return modalita;
    }

    public World getMondo() {
        return mondo;
    }

    public List<Player> getGiocatori() {
        return Collections.unmodifiableList(giocatori);
    }

    public Player getGiocatoreCorrente() {
        return giocatori.get(indiceGiocatoreCorrente);
    }
}
