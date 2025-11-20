
/**
 * Interfaz Elemento (cascarón del patrón Visitor).
 * Las clases concretas (Persona / Estudiante / Docente) implementan aceptar(Visitante).
 */
public interface Elemento {
    void aceptar(Visitante visitante);
}