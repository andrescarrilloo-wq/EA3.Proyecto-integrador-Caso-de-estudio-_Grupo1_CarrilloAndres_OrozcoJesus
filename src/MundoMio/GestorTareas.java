import java.util.*;

/**
 * =====================================================
 * R4 - TAREAS PENDIENTES
 * =====================================================
 * Requisito de negocio:
 *   Lista de tareas del equipo de desarrollo.
 *   Se gestionan por prioridad y se atienden de la más
 *   urgente a la menos urgente (simula cola de prioridad).
 *
 * TDA seleccionado: Ordenamiento / Cola de prioridad
 * Implementación JCF principal: PriorityQueue<Tarea>
 *
 * Justificación:
 *   - PriorityQueue mantiene el orden automáticamente (O(log n)).
 *   - Alternativas válidas según rúbrica:
 *       · Collections.sort() sobre un ArrayList
 *       · TreeSet (orden natural)
 *   - Se eligió PriorityQueue por ser la más natural para
 *     "atender la más urgente primero".
 *
 * En la demo se muestra primero la lista en desorden
 * y luego la atención ya priorizada.
 */
public class GestorTareas {

    private final PriorityQueue<Tarea> colaPrioridad = new PriorityQueue<>();
    private final List<Tarea> listaDesordenada = new ArrayList<>();

    public void agregarTarea(String descripcion, int prioridad) {
        Tarea t = new Tarea(descripcion, prioridad);
        colaPrioridad.offer(t);
        listaDesordenada.add(t);
    }

    /** Devuelve las tareas tal como se ingresaron (desordenadas) */
    public List<Tarea> obtenerTareasDesordenadas() {
        return new ArrayList<>(listaDesordenada);
    }

    /** Atiende la más urgente - O(log n) */
    public Tarea atenderSiguiente() {
        return colaPrioridad.poll();
    }

    public boolean hayTareas() {
        return !colaPrioridad.isEmpty();
    }

    /**
     * Alternativa con Collections.sort() (mencionada en la rúbrica)
     */
    public List<Tarea> ordenarConCollectionsSort() {
        List<Tarea> copia = new ArrayList<>(listaDesordenada);
        Collections.sort(copia);
        return copia;
    }
}
