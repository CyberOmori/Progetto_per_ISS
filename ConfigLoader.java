package redhorizon.dati;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Legge dal file JSON i dati delle zone (nomi, descrizioni, collegamenti, oggetti).
 * Restituisce solo dati grezzi (ZoneData): non crea le zone vere e proprie,
 * perché il livello Dati non deve conoscere la logica di gioco.
 */
public class ConfigLoader {

    /**
     * @param nomeFile nome del file dentro src/main/resources (per esempio "zone.json")
     * @return la lista delle zone lette dal file
     * @throws IllegalArgumentException se il file non esiste o non è valido
     */
    public List<ZoneData> caricaZone(String nomeFile) {
        InputStream flusso = ConfigLoader.class.getResourceAsStream("/" + nomeFile);
        if (flusso == null) {
            throw new IllegalArgumentException("File di configurazione non trovato: " + nomeFile);
        }

        try (Reader lettore = new InputStreamReader(flusso, StandardCharsets.UTF_8)) {
            ZoneData[] zone = new Gson().fromJson(lettore, ZoneData[].class);
            if (zone == null || zone.length == 0) {
                throw new IllegalArgumentException("Il file di configurazione è vuoto: " + nomeFile);
            }
            return new ArrayList<>(Arrays.asList(zone));
        } catch (IOException | JsonParseException e) {
            throw new IllegalArgumentException("File di configurazione non valido: " + nomeFile, e);
        }
    }
}
