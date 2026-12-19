package redhorizon.logica;

/** Il ruolo Ingegnere (implementa la Strategy Role). */
public class Ingegnere implements Role {

    @Override
    public String getNome() {
        return "Ingegnere";
    }
}
