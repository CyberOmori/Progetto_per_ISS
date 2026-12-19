package redhorizon.presentazione;

import redhorizon.logica.Comando;

import java.util.Arrays;
import java.util.List;

/**
 * Trasforma il testo scritto dal giocatore in un Comando.
 * Controlla che il comando esista e che abbia l'argomento (non è sempre necessario ci sia un argomento).
 * Se qualcosa non va lancia l'eccezione IllegalArgumentException con un messaggio chiaro.
 */

public class CommandParser {

    private static final List<String> COMANDI_VALIDI = Arrays.asList("muoviti", "esamina", "raccogli", "esci");
    private static final List<String> COMANDI_CON_ARGOMENTO_OBBLIGATORIO = Arrays.asList("muoviti", "raccogli");

    public Comando interpreta(String testo)
    {
        if (testo == null || testo.trim().isEmpty())
        {
            throw new IllegalArgumentException("Non hai scritto nessun comando. " + elencoComandi());
        }

        String testoPulito = testo.trim();
        int posizioneSpazio = testoPulito.indexOf(' ');

        String nome;
        String argomento;

        if (posizioneSpazio == -1)
        {
            nome = testoPulito.toLowerCase();
            argomento = "";
        }
        else
        {
            nome = testoPulito.substring(0, posizioneSpazio).toLowerCase();
            argomento = testoPulito.substring(posizioneSpazio + 1).trim();
        }

        if (!COMANDI_VALIDI.contains(nome))
        {
            throw new IllegalArgumentException("Comando non riconosciuto: \"" + nome + "\". " + elencoComandi());
        }
        if (COMANDI_CON_ARGOMENTO_OBBLIGATORIO.contains(nome) && argomento.isEmpty())
        {
            throw new IllegalArgumentException("Il comando \"" + nome + "\" vuole un argomento. Esempio: "
                    + nome + (nome.equals("muoviti") ? " Foresta" : " Razione di emergenza"));
        }
        return new Comando(nome, argomento);
    }

    private String elencoComandi() {
        return "Comandi disponibili: " + String.join(", ", COMANDI_VALIDI) + ".";
    }
}
