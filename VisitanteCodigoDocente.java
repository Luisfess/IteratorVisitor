

/**
 * Visitante que valida que el código del docente tenga como máximo 4 dígitos.
 */
public class VisitanteCodigoDocente implements Visitante {

    @Override
    public void visitarEstudiante(Estudiante estudiante) {
        // No aplica a estudiantes
    }

    @Override
    public void visitarDocente(Docente docente) {
        String codigo = docente.getCodigo();
        if (codigo == null || codigo.trim().isEmpty()) {
            System.out.printf("[CÓDIGO] Docente %s no tiene código%n", docente.getNombres());
            return;
        }
        // Extraer solo dígitos
        String soloDigitos = codigo.replaceAll("\\D", "");
        if (soloDigitos.length() > 4) {
            System.out.printf("[ERROR CÓDIGO] Docente %s tiene código con más de 4 dígitos: %s%n",
                    docente.getNombres(), codigo);
        } else {
            System.out.printf("[CÓDIGO OK] Docente %s código: %s%n", docente.getNombres(), codigo);
        }
    }
}