package redhorizon.logica;

/**
 * PATTERN STRATEGY: ogni ruolo è una strategia diversa.
 * Per ora un ruolo ha solo il nome; i bonus e le abilità dei ruoli
 * arriveranno negli sprint successivi, aggiungendo metodi a questa interfaccia.
 */
public interface Role {

    String getNome();
}
