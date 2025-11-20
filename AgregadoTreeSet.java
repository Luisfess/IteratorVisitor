

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

/**
 * Agregado concreto basado en TreeSet.
 * Usa un Comparator explícito para ordenar por código (si existe) y luego por nombres.
 */
public class AgregadoTreeSet implements AgregadoPersonas {
    private final Set<Persona> conjunto;

    public AgregadoTreeSet() {
        Comparator<Persona> comparador = Comparator
                .comparing((Persona p) -> p.getCodigo() == null ? "" : p.getCodigo())
                .thenComparing(p -> p.getNombres() == null ? "" : p.getNombres());
        this.conjunto = new TreeSet<>(comparador);
    }

    public void agregar(Persona p) {
        conjunto.add(p);
    }

    public void eliminar(Persona p) {
        conjunto.remove(p);
    }

    @Override
    public Iterador iterador() {
        return new IteradorTreeSet(conjunto.iterator());
    }
}