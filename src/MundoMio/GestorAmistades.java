import java.util.*;

/**
 * =====================================================
 * R2 - RED DE AMISTAD (Grafo no dirigido)
 * =====================================================
 * TDA: Grafo
 * Implementación: HashMap<String, ArrayList<String>>
 * (lista de adyacencia usando IDs)
 *
 * Justificación:
 * - HashMap da acceso O(1) a la lista de amigos.
 * - La inserción mutua (A→B y B→A) garantiza grafo no dirigido.
 * - Permite añadir/eliminar amistades rápidamente.
 */
public class GestorAmistades {

    private final Map<String, List<String>> amistades = new HashMap<>(); // id → lista de ids amigos

    public void inicializarUsuario(String id) {
        amistades.putIfAbsent(id, new ArrayList<>());
    }

    /**
     * Añade amistad mutua (grafo no dirigido).
     * Garantiza: A → B  y  B → A
     */
    public boolean agregarAmigo(String idA, String idB) {
        if (!amistades.containsKey(idA) || !amistades.containsKey(idB)) {
            return false;
        }
        if (idA.equals(idB)) return false;

        List<String> amigosA = amistades.get(idA);
        List<String> amigosB = amistades.get(idB);

        if (amigosA.contains(idB)) return false; // ya son amigos

        amigosA.add(idB);   // A → B
        amigosB.add(idA);   // B → A
        return true;
    }

    public boolean eliminarAmigo(String idA, String idB) {
        if (!amistades.containsKey(idA) || !amistades.containsKey(idB)) {
            return false;
        }
        boolean ok = amistades.get(idA).remove(idB);
        amistades.get(idB).remove(idA);
        return ok;
    }

    public List<String> obtenerAmigos(String id) {
        return amistades.getOrDefault(id, Collections.emptyList());
    }
}
