package redhorizon.logica;

import redhorizon.dati.OggettoData;
import redhorizon.dati.ZoneData;

import java.util.Arrays;
import java.util.List;

/** Dati di prova usati dai test: tre zone in fila (Navicella - Foresta - Cava). */
public class DatiDiProva {

    public static List<ZoneData> treZone() {
        ZoneData navicella = new ZoneData("Navicella", "Il relitto.",
                Arrays.asList("Foresta"),
                Arrays.asList(new OggettoData("Razione", "Una razione sigillata.")));
        ZoneData foresta = new ZoneData("Foresta", "Alberi rossi.",
                Arrays.asList("Navicella", "Cava"),
                Arrays.asList(new OggettoData("Frutti", "Frutti dolci."), new OggettoData("Radice", "Una radice.")));
        ZoneData cava = new ZoneData("Cava", "Roccia e buio.",
                Arrays.asList("Foresta"),
                Arrays.asList());
        return Arrays.asList(navicella, foresta, cava);
    }
}
