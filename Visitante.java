

/**
 * Interfaz Visitante (cascarón).
 * Define un método visit para cada tipo concreto de elemento.
 */
public interface Visitante {
    void visitarEstudiante(Estudiante estudiante);
    void visitarDocente(Docente docente);
} 

