

import java.util.List;

/**
 * Clase abstracta Persona que actúa como Elemento concreto en el patrón Visitor.
 */
public abstract class Persona implements Elemento {
    protected final String codigo;
    protected final String nombres;
    protected final String direccion;       
    protected final List<String> telefonos; 

    public Persona(String codigo, String nombres, String direccion, List<String> telefonos) {
        this.codigo = codigo;
        this.nombres = nombres;
        this.direccion = direccion;
        this.telefonos = telefonos;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombres() {
        return nombres;
    }

    public String getDireccion() {
        return direccion;
    }

    public List<String> getTelefonos() {
        return telefonos;
    }

    @Override
    public String toString() {
        return String.format("%s[codigo=%s, nombres=%s, direccion=%s, telefonos=%s]",
                this.getClass().getSimpleName(), codigo, nombres,
                direccion == null ? "" : direccion,
                telefonos == null ? "[]" : telefonos.toString());
    }
}