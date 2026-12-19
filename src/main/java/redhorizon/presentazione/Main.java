package redhorizon.presentazione;

import redhorizon.logica.Comando;
import redhorizon.logica.GameManager;
import redhorizon.logica.GameMode;
import redhorizon.logica.Player;

import java.util.ArrayList;
import java.util.List;

/**
 * Punto di partenza del gioco: menu iniziale (modalità e ruoli) e ciclo dei comandi.
 * Per avviarlo: mvn compile exec:java
 */
public class Main {

    public static void main(String[] args) {
        new Main().avvia(new ConsoleView(), new GameManager());
    }

    public void avvia(ConsoleView vista, GameManager gestore) {
        CommandParser parser = new CommandParser();

        vista.mostra("=== A NEW RED WORLD ===");
        vista.mostra("Sei atterrato su Kepler-186f, un pianeta dalle foglie rosse. Ripara la navicella e chiedi aiuto!");
        vista.mostra("");

        GameMode modalita = scegliModalita(vista);
        if (modalita == null) {
            return; // l'input è finito
        }
        gestore.avviaPartita(modalita);

        if (!scegliGiocatori(vista, gestore, modalita)) {
            return; // l'input è finito
        }

        vista.mostra("");
        vista.mostra("Comandi: muoviti <zona>, esamina [oggetto], raccogli <oggetto>, esci");
        vista.mostra("");
        vista.mostra(gestore.eseguiComando(new Comando("esamina", "")));

        // Ciclo principale: legge un comando, lo esegue e mostra la risposta
        while (gestore.partitaInCorso()) {
            Player giocatore = gestore.getGiocatoreCorrente();
            vista.mostra("");
            String testo = vista.chiedi("[" + giocatore.getNome() + " - "
                    + giocatore.getRuolo().getNome() + "] > ");
            if (testo == null) {
                return; // l'input è finito
            }
            try {
                Comando comando = parser.interpreta(testo);
                vista.mostra(gestore.eseguiComando(comando));
            } catch (IllegalArgumentException errore) {
                vista.mostra(errore.getMessage());
            }
        }
    }

    /** Chiede la modalità finché la scelta non è valida. Restituisce null se l'input finisce. */
    private GameMode scegliModalita(ConsoleView vista) {
        while (true) {
            String scelta = vista.chiedi("Scegli la modalità: 1 = Giocatore singolo, 2 = Cooperativa (2 giocatori): ");
            if (scelta == null) {
                return null;
            }
            if (scelta.trim().equals("1")) {
                return GameMode.SINGOLO;
            }
            if (scelta.trim().equals("2")) {
                return GameMode.COOPERATIVA;
            }
            vista.mostra("Scelta non valida: scrivi 1 oppure 2.");
        }
    }

    /** Chiede nomi e ruoli. Restituisce false se l'input finisce prima del termine. */
    private boolean scegliGiocatori(ConsoleView vista, GameManager gestore, GameMode modalita) {
        int numeroGiocatori = modalita.getNumeroGiocatori();

        // Nomi dei giocatori (non possono essere vuoti)
        List<String> nomi = new ArrayList<>();
        for (int i = 1; i <= numeroGiocatori; i++) {
            String nome = "";
            while (nome.trim().isEmpty()) {
                nome = vista.chiedi("Nome del giocatore " + i + ": ");
                if (nome == null) {
                    return false;
                }
            }
            nomi.add(nome.trim());
        }

        // In modalità singola il ruolo è sempre Ingegnere
        if (modalita == GameMode.SINGOLO) {
            vista.mostra("In modalità singola il tuo ruolo è Ingegnere.");
            List<String> ruoli = new ArrayList<>();
            ruoli.add("Ingegnere");
            gestore.impostaGiocatori(nomi, ruoli);
            return true;
        }

        // In cooperativa si sceglie un ruolo a testa; ci deve essere almeno un Ingegnere
        vista.mostra("Ruoli disponibili: " + String.join(", ", GameManager.getNomiRuoli())
                + ". Nella squadra ci deve essere almeno un Ingegnere.");
        while (true) {
            List<String> ruoli = new ArrayList<>();
            for (String nome : nomi) {
                String ruolo = vista.chiedi("Ruolo di " + nome + ": ");
                if (ruolo == null) {
                    return false;
                }
                ruoli.add(ruolo.trim());
            }
            try {
                gestore.impostaGiocatori(nomi, ruoli);
                return true;
            } catch (IllegalArgumentException errore) {
                vista.mostra(errore.getMessage() + " Riprova a scegliere i ruoli.");
            }
        }
    }
}
