# A New Red World

Gioco testuale scritto in Java e ambientato su Kepler-186f, per 1 o 2 giocatori.

**Stato: versione 0.1.0 – Sprint 1** (avvio partita, modalità, ruolo, movimento tra le zone, esamina e raccogli oggetti).

## Cosa serve
- JDK 17
- Maven (è già incluso in IntelliJ IDEA, mentre da terminale serve installarlo)
## Come si usa
```
mvn test                 # lancia tutti i test JUnit
mvn compile exec:java    # avvia il gioco
```

## Comandi del gioco
| Comando | Cosa fa |
|---|---|
| `muoviti <zona>` | ti sposti in una zona collegata (es. `muoviti foresta`) |
| `esamina` | descrive la zona in cui sei, con oggetti e zone raggiungibili |
| `esamina <oggetto>` | mostra la descrizione di un oggetto (nella zona o nel tuo inventario) |
| `raccogli <oggetto>` | metti un oggetto della zona nel tuo inventario |
| `esci` | termina la partita |

Le zone sono Navicella – Foresta – Cava. Dalla Navicella non si va direttamente alla Cava.
In modalità cooperativa i due giocatori si alternano dopo ogni `muoviti` o `raccogli` riuscito.

## Struttura del progetto (3 livelli)
```
src/main/java/redhorizon/
  presentazione/   ConsoleView, CommandParser, Main        (quello che vede il giocatore)
  logica/          GameManager (Facade), World, Zone, ZoneFactory (Factory Method),
                   Player, Role + ruoli (Strategy), Item, Inventory, Comando, GameMode
  dati/            ConfigLoader, ZoneData, OggettoData       (lettura del file JSON)
src/main/resources/zone.json    le zone, le descrizioni e gli oggetti
src/test/java/                  i test JUnit
```
Regola dei livelli: la presentazione usa la logica, la logica usa i dati, mai al contrario.
