package redhorizon.presentazione;

import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/**
 * Gestisce l'interazione con il giocatore tramite il  terminale.
 * Permette di leggere gli input e mostrare messaggi a schermo.
 */

public class ConsoleView {

    private final Scanner scanner;
    private final PrintStream uscita;

    public ConsoleView() {
        this(System.in, new PrintStream(System.out, true, StandardCharsets.UTF_8));
    }

    public ConsoleView(InputStream ingresso, PrintStream uscita) {
        this.scanner = new Scanner(ingresso, StandardCharsets.UTF_8);
        this.uscita = uscita;
    }

    //Legge una riga. Restituisce NULL se l'input è finito
    public String leggiInput() {
        if (!scanner.hasNextLine()) {
            return null;
        }
        return scanner.nextLine();
    }

    //Mostra una domanda e legge la risposta
    public String chiedi(String domanda) {
        uscita.print(domanda);
        return leggiInput();
    }

    //Mostra un messaggio e va a capo
    public void mostra(String testo) {
        uscita.println(testo);
    }
}
