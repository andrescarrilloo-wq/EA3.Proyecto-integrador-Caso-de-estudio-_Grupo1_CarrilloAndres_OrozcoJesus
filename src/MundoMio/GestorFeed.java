import java.util.*;

/**
 * =====================================================
 * R3 - FEED DE NOTICIAS
 * =====================================================
 * Requisito de negocio:
 *   El feed de un usuario muestra las últimas 5 publicaciones
 *   de sus amigos en orden cronológico inverso (la más reciente
 *   primero). Se requiere una estructura LIFO (Last In, First Out).
 *
 * TDA seleccionado: Pila (LIFO)
 * Implementación JCF: ArrayDeque<Publicacion>
 *
 * Justificación:
 *   - ArrayDeque es la implementación moderna de pila recomendada
 *     por Oracle (más eficiente que la clase Stack legacy).
 *   - push / pop en O(1).
 *   - Cada usuario tiene su propia pila de publicaciones.
 *
 * Para la demostración se puede mostrar primero el contenido
 * en el orden en que llegó (desordenado) y luego el feed
 * ya ordenado de más reciente a más antigua.
 */
public class GestorFeed {

    private final Map<String, Deque<Publicacion>> publicaciones = new HashMap<>();

    public void inicializarUsuario(String id) {
        publicaciones.putIfAbsent(id, new ArrayDeque<>());
    }

    /** Publicar (apilar) - Complejidad O(1) */
    public void publicar(String idUsuario, String nombreUsuario, String contenido) {
        if (!publicaciones.containsKey(idUsuario)) return;
        Publicacion pub = new Publicacion(idUsuario, nombreUsuario, contenido);
        publicaciones.get(idUsuario).push(pub);
    }

    /**
     * Devuelve todas las publicaciones de los amigos
     * en el orden en que fueron apiladas (sin ordenar por tiempo).
     * Sirve para mostrar el "desorden" inicial.
     */
    public List<Publicacion> obtenerPublicacionesSinOrdenar(List<String> amigosIds) {
        List<Publicacion> todas = new ArrayList<>();
        for (String amigoId : amigosIds) {
            Deque<Publicacion> pila = publicaciones.get(amigoId);
            if (pila != null) {
                for (Publicacion p : pila) {
                    todas.add(p);
                }
            }
        }
        return todas;
    }

    /**
     * Genera el feed ordenado: últimas 5 publicaciones
     * de los amigos, de más reciente a más antigua (LIFO + timestamp).
     */
    public List<Publicacion> obtenerFeedOrdenado(String idUsuario, List<String> amigosIds) {
        PriorityQueue<Publicacion> candidatas = new PriorityQueue<>(
                (a, b) -> Long.compare(b.getTimestamp(), a.getTimestamp())
        );

        for (String amigoId : amigosIds) {
            Deque<Publicacion> pila = publicaciones.get(amigoId);
            if (pila != null) {
                for (Publicacion p : pila) {
                    candidatas.offer(p);
                }
            }
        }

        List<Publicacion> feed = new ArrayList<>();
        int contador = 0;
        while (!candidatas.isEmpty() && contador < 5) {
            feed.add(candidatas.poll());
            contador++;
        }
        return feed;
    }
}
