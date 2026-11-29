import java.util.HashMap;
import java.util.Map;

/**
 * Clase Login
 * -------------------------------------------------
 * Gestiona el inicio de sesión de los usuarios.
 * Además controla el límite de búsquedas:
 *   - Máximo 3 búsquedas por sesión.
 *   - Si se supera, se bloquea por 1 hora.
 */
public class Login {

    private Usuario usuarioActual;
    private int busquedasRealizadas;
    private long bloqueadoHasta;          // timestamp en milisegundos
    private static final int MAX_BUSQUEDAS = 3;
    private static final long BLOQUEO_MS = 60 * 60 * 1000; // 1 hora

    private final Map<String, String> credenciales = new HashMap<>(); // id → nombre (simple)

    public Login() {
        this.busquedasRealizadas = 0;
        this.bloqueadoHasta = 0;
    }

    /** Registra las credenciales de un usuario al crearlo */
    public void registrarCredencial(String id, String nombre) {
        credenciales.put(id, nombre);
    }

    /**
     * Intenta iniciar sesión con un ID.
     * @return true si el login fue exitoso
     */
    public boolean iniciarSesion(String id, GestorUsuarios gestor) {
        Usuario u = gestor.buscarPorId(id);
        if (u == null) {
            return false;
        }
        this.usuarioActual = u;
        this.busquedasRealizadas = 0;
        this.bloqueadoHasta = 0;
        return true;
    }

    public void cerrarSesion() {
        this.usuarioActual = null;
        this.busquedasRealizadas = 0;
    }

    public Usuario getUsuarioActual() {
        return usuarioActual;
    }

    public boolean haySesionActiva() {
        return usuarioActual != null;
    }

    /**
     * Controla el límite de búsquedas.
     * @return true si se puede buscar, false si está bloqueado
     */
    public boolean puedeBuscar() {
        long ahora = System.currentTimeMillis();

        // Si estaba bloqueado pero ya pasó la hora
        if (bloqueadoHasta > 0 && ahora >= bloqueadoHasta) {
            bloqueadoHasta = 0;
            busquedasRealizadas = 0;
        }

        if (bloqueadoHasta > 0 && ahora < bloqueadoHasta) {
            return false; // todavía bloqueado
        }

        return busquedasRealizadas < MAX_BUSQUEDAS;
    }

    /** Registra una búsqueda realizada */
    public void registrarBusqueda() {
        busquedasRealizadas++;
        if (busquedasRealizadas >= MAX_BUSQUEDAS) {
            bloqueadoHasta = System.currentTimeMillis() + BLOQUEO_MS;
        }
    }

    public int getBusquedasRestantes() {
        return Math.max(0, MAX_BUSQUEDAS - busquedasRealizadas);
    }

    public boolean estaBloqueado() {
        return bloqueadoHasta > 0 && System.currentTimeMillis() < bloqueadoHasta;
    }

    public long minutosRestantesBloqueo() {
        if (!estaBloqueado()) return 0;
        long restante = bloqueadoHasta - System.currentTimeMillis();
        return (restante / 1000) / 60;
    }
}
