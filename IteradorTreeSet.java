

import java.util.NoSuchElementException;
import java.util.Iterator;

/**
 * Iterador que envuelve Iterator para TreeSet.
 * usamos el iterador de Java internamente (calificado).
 */

public class IteradorTreeSet implements Iterador {
    private final Iterator<Persona> iter;

    public IteradorTreeSet(Iterator<Persona> iter) {
        this.iter = iter;
    }

    @Override
    public boolean tieneSiguiente() {
        return iter.hasNext();
    }

    @Override
    public Persona siguiente() {
        if (!iter.hasNext()) throw new NoSuchElementException("No hay más elementos");
        return iter.next();
    }
}