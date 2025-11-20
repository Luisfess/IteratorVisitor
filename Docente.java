
import java.util.List;

/**
 * Docente: elemento concreto.
 */
public class Docente extends Persona {
    public Docente(String codigo, String nombres, String direccion, List<String> telefonos) {
        super(codigo, nombres, direccion, telefonos);
    }

    @Override
    public void aceptar(Visitante visitante) {
        visitante.visitarDocente(this);
    }
}