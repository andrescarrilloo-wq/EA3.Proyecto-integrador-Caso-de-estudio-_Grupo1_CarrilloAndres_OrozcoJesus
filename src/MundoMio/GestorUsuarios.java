import java.util.HashMap;
import java.util.Map;

/**
 * =====================================================
 * R1 - MANEJO DE USUARIOS
 * =====================================================
 * TDA: Mapa (Hash)
 * Implementación: HashMap<String, Usuario>
 * Complejidad de búsqueda: O(1) promedio
 *
 * Justificación:
 * - Necesitamos buscar por ID en O(1).
 * - Los usuarios no requieren orden → HashMap es ideal.
 * - TreeMap sería O(log n) e innecesario.
 * - ArrayList + búsqueda lineal sería O(n).
 */
public class GestorUsuarios {

    private final Map<String, Usuario> usuarios = new HashMap<>();
    private final Map<String, String> nombreAId = new HashMap<>(); // nombre → id (para buscar por nombre)

    public Usuario agregarUsuario(String nombre, String pasatiempo) {
        String id = Cifrador.generarId(nombre);
        Usuario nuevo = new Usuario(id, nombre, pasatiempo);
        usuarios.put(id, nuevo);
        nombreAId.put(nombre.toLowerCase(), id);
        return nuevo;
    }

    /** Búsqueda por ID - O(1) promedio */
    public Usuario buscarPorId(String id) {
        return usuarios.get(id);
    }

    /** Búsqueda por nombre */
    public Usuario buscarPorNombre(String nombre) {
        String id = nombreAId.get(nombre.toLowerCase());
        if (id == null) return null;
        return usuarios.get(id);
    }

    public boolean existe(String id) {
        return usuarios.containsKey(id);
    }

    public int cantidad() {
        return usuarios.size();
    }

    public Map<String, Usuario> getTodos() {
        return usuarios;
    }
}
