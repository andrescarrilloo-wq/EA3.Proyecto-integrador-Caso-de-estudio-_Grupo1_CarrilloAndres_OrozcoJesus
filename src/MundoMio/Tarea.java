/**
 * Clase Tarea (R4)
 * Se ordena por prioridad (1 = más urgente).
 */
public class Tarea implements Comparable<Tarea> {
    private final String descripcion;
    private final int prioridad;

    public Tarea(String descripcion, int prioridad) {
        this.descripcion = descripcion;
        this.prioridad = prioridad;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getPrioridad() {
        return prioridad;
    }

    @Override
    public int compareTo(Tarea otra) {
        return Integer.compare(this.prioridad, otra.prioridad);
    }

    @Override
    public String toString() {
        return "[Prioridad " + prioridad + "] " + descripcion;
    }
}
