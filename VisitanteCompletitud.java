import java.util.List;
/**
 * Visitante que valida que una Persona tenga datos completos.
 * Si faltan datos, "notifica" por consola.
 */
public class VisitanteCompletitud implements Visitante {

    @Override
    public void visitarEstudiante(Estudiante estudiante) {
        comprobarCompletitud(estudiante);
    }

    @Override
    public void visitarDocente(Docente docente) {
        comprobarCompletitud(docente);
    }

    private void comprobarCompletitud(Persona p) {
        boolean completo = true;
        StringBuilder sb = new StringBuilder();

        if (p.getCodigo() == null || p.getCodigo().trim().isEmpty()) {
            completo = false;
            sb.append("Código faltante; ");
        }
        if (p.getNombres() == null || p.getNombres().trim().isEmpty()) {
            completo = false;
            sb.append("Nombres faltantes; ");
        }
        if (p.getDireccion() == null || p.getDireccion().trim().isEmpty()) {
            completo = false;
            sb.append("Dirección faltante; ");
        }
        List<String> teles = p.getTelefonos();
        if (teles == null || teles.isEmpty()) {
            completo = false;
            sb.append("Teléfonos faltantes; ");
        } else {
            // Validación ligera: que al menos uno tenga dígitos (puedes simplificar o usar regex)
            boolean algunoValido = teles.stream().anyMatch(t -> t != null && t.trim().matches(".*\\d.*"));
            if (!algunoValido) {
                completo = false;
                sb.append("Teléfonos inválidos; ");
            }
        }

        if (!completo) {
            System.out.println("[INCOMPLETO] " + p + " -> " + sb.toString());
        } else {
            System.out.println("[COMPLETO] " + p);
        }
    }
}