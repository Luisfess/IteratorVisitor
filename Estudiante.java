
import java.util.List;

/**
 * Estudiante: elemento concreto.
 */
public class Estudiante extends Persona {
    public Estudiante(String codigo, String nombres, String direccion, List<String> telefonos) {
        super(codigo, nombres, direccion, telefonos);
    }

    @Override
    public void aceptar(Visitante visitante) {
        visitante.visitarEstudiante(this);
    }
}