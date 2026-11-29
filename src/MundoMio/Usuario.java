/**
 * Clase Usuario
 * -------------------------------------------------
 * Principio de POO: ENCAPSULAMIENTO
 * El ID es generado con Cifrado César a partir del nombre
 * + número secuencial de registro. Es inmutable.
 */
public class Usuario {
    private final String id;          // ID cifrado (César + número)
    private final String nombre;      // Nombre original
    private String pasatiempo;

    public Usuario(String id, String nombre, String pasatiempo) {
        this.id = id;
        this.nombre = nombre;
        this.pasatiempo = pasatiempo;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPasatiempo() {
        return pasatiempo;
    }

    public void setPasatiempo(String pasatiempo) {
        this.pasatiempo = pasatiempo;
    }

    @Override
    public String toString() {
        return nombre + " (" + id + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Usuario u = (Usuario) o;
        return id.equals(u.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
