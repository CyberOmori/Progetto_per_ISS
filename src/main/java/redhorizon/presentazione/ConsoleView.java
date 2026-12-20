package redhorizon.presentazione;

import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/**
 * La vista a terminale: legge quello che scrive il giocatore e mostra i messaggi.
 * Ha anche un costruttore con ingresso e uscita personalizzati, così nei test
 * possiamo "scrivere" i comandi e leggere le risposte senza usare la tastiera.
 */
public class ConsoleView 
{

    private final Scanner scanner;
    private final PrintStream uscita;

    public ConsoleView() 
    {
        this(System.in, new PrintStream(System.out, true, StandardCharsets.UTF_8));
    }

    public ConsoleView(InputStream ingresso, PrintStream uscita) 
    {
        this.scanner = new Scanner(ingresso, StandardCharsets.UTF_8);
        this.uscita = uscita;
    }

    /** Legge una riga. Restituisce null se l'input è finito. */
    public String leggiInput() 
    {
        if (!scanner.hasNextLine()) 
        {
            return null;
        }
        return scanner.nextLine();
    }

    /** Mostra una domanda (senza andare a capo) e legge la risposta. */
    public String chiedi(String domanda) 
    {
        uscita.print(domanda);
        return leggiInput();
    }

    /** Mostra un messaggio e va a capo. */
    public void mostra(String testo) 
    {
        uscita.println(testo);
    }
}
