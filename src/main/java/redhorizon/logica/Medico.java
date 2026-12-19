package redhorizon.logica;

/** Il ruolo Medico (implementa la Strategy Role). */
public class Medico implements Role {

    @Override
    public String getNome() {
        return "Medico";
    }
}
