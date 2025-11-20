

import java.util.ArrayList;
import java.util.List;

/**
 * Agregado concreto basado en ArrayList.
 */
public class AgregadoArrayList implements AgregadoPersonas {
    private final List<Persona> interno = new ArrayList<>();

    public void agregar(Persona p) {
        interno.add(p);
    }

    public void eliminar(Persona p) {
        interno.remove(p);
    }

    @Override
    public Iterador iterador() {
        return new IteradorArrayList(interno);
    }
}