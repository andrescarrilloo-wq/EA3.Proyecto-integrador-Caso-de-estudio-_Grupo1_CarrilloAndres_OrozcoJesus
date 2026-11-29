/**
 * Clase Publicacion
 * Se utiliza en el Feed de Noticias (R3 - Pila LIFO).
 */
public class Publicacion {
    private static long contador = 0;

    private final String idUsuario;
    private final String nombreUsuario;
    private final String contenido;
    private final long timestamp;

    public Publicacion(String idUsuario, String nombreUsuario, String contenido) {
        this.idUsuario = idUsuario;
        this.nombreUsuario = nombreUsuario;
        this.contenido = contenido;
        this.timestamp = ++contador;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public String getContenido() {
        return contenido;
    }

    public long getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return nombreUsuario + ": " + contenido;
    }
}
