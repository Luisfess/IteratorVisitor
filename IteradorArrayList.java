

import java.util.List;
import java.util.NoSuchElementException;

/**
 * Iterador para ArrayList (estado de iteración interno).
 */
public class IteradorArrayList implements Iterador {
    private final List<Persona> lista;
    private int posicion = 0;

    public IteradorArrayList(List<Persona> lista) {
        this.lista = lista;
    }

    @Override
    public boolean tieneSiguiente() {
        return posicion < lista.size();
    }

    @Override
    public Persona siguiente() {
        if (!tieneSiguiente()) throw new NoSuchElementException("No hay más elementos");
        return lista.get(posicion++);
    }
}