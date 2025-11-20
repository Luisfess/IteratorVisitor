
import java.util.Arrays;

/**
 * Clase Main que demuestra los dos agregados/iteradores y la aplicación de visitantes.
 */

public class Main {
    public static void main(String[] args) {
        Persona est1 = new Estudiante("2021001", "Ana Pérez",
                "Calle Falsa 123",
                Arrays.asList("555-1111"));

        Persona est2 = new Estudiante("", "Luis",
                null,
                Arrays.asList()); // incompleto

        Persona doc1 = new Docente("1234", "Dr. Gómez",
                "Av. Principal 45",
                Arrays.asList("555-2222"));

        Persona doc2 = new Docente("12345", "Prof. CódigoLargo",
                "Av. Secundaria 7",
                Arrays.asList("555-3333")); // código >4

        // Agregado ArrayList
        AgregadoArrayList agregadoLista = new AgregadoArrayList();
        agregadoLista.agregar(est1);
        agregadoLista.agregar(est2);
        agregadoLista.agregar(doc1);
        agregadoLista.agregar(doc2);

        // Agregado TreeSet (ordenado por comparator)
        AgregadoTreeSet agregadoTree = new AgregadoTreeSet();
        agregadoTree.agregar(est1);
        agregadoTree.agregar(est2);
        agregadoTree.agregar(doc1);
        agregadoTree.agregar(doc2);

        Visitante completitud = new VisitanteCompletitud();
        Visitante validacionCodigo = new VisitanteCodigoDocente();

        System.out.println("=== Recorrido AgregadoArrayList ===");
        Iterador itLista = agregadoLista.iterador();
        while (itLista.tieneSiguiente()) {
            Persona p = itLista.siguiente();
            p.aceptar(completitud);
            p.aceptar(validacionCodigo);
        }

        System.out.println("\n=== Recorrido AgregadoTreeSet ===");
        Iterador itTreeAsc = agregadoTree.iterador();
        while (itTreeAsc.tieneSiguiente()) {
            Persona p = itTreeAsc.siguiente();
            p.aceptar(completitud);
            p.aceptar(validacionCodigo);
        }

    }
}