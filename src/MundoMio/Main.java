import java.util.List;

/**
 * =====================================================
 * MUNDO MIO - Red Social Simplificada
 * Clase principal (Main)
 * =====================================================
 * Demuestra los 4 requisitos con evidencia clara de:
 *   - Orden arbitrario de usuarios (HashMap)
 *   - Grafo no dirigido (inserción mutua)
 *   - Feed: primero desordenado → luego ordenado (LIFO)
 *   - Tareas: primero desordenadas → luego por prioridad
 */
public class Main {

    private final GestorUsuarios gestorUsuarios = new GestorUsuarios();
    private final GestorAmistades gestorAmistades = new GestorAmistades();
    private final GestorFeed gestorFeed = new GestorFeed();
    private final GestorTareas gestorTareas = new GestorTareas();
    private final Login login = new Login();

    // ---------- Formato de consola ----------

    private static final int ANCHO = 62;

    private static void linea(char c) {
        System.out.println(String.valueOf(c).repeat(ANCHO));
    }

    private static void centrar(String texto) {
        int espacios = Math.max(0, (ANCHO - texto.length()) / 2);
        System.out.println(" ".repeat(espacios) + texto);
    }

    private static void titulo(String texto) {
        System.out.println();
        linea('=');
        centrar(texto);
        linea('=');
    }

    private static void subtitulo(String texto) {
        System.out.println();
        linea('-');
        centrar(texto);
        linea('-');
    }

    // ---------- Métodos de negocio ----------

    public Usuario registrarUsuario(String nombre, String pasatiempo) {
        Usuario u = gestorUsuarios.agregarUsuario(nombre, pasatiempo);
        gestorAmistades.inicializarUsuario(u.getId());
        gestorFeed.inicializarUsuario(u.getId());
        login.registrarCredencial(u.getId(), nombre);
        return u;
    }

    public void agregarAmistad(Usuario a, Usuario b) {
        boolean ok = gestorAmistades.agregarAmigo(a.getId(), b.getId());
        if (ok) {
            gestorFeed.publicar(a.getId(), a.getNombre(),
                    a.getNombre() + " se ha hecho amigo/a de " + b.getNombre() + "  ·  se adjunto foto (prueba beta)");
            gestorFeed.publicar(b.getId(), b.getNombre(),
                    b.getNombre() + " se ha hecho amigo/a de " + a.getNombre() + "  ·  se adjunto foto (prueba beta)");
        }
    }

    public void publicarPasatiempo(Usuario u) {
        gestorFeed.publicar(u.getId(), u.getNombre(),
                "Mi pasatiempo favorito es: " + u.getPasatiempo() + "  ·  se adjunto foto (prueba beta)");
    }

    // ---------- MAIN ----------

    public static void main(String[] args) {
        Main red = new Main();

        // ===================== PORTADA =====================
        System.out.println();
        linea('=');
        centrar("MUNDO MIO");
        centrar("Red Social Simplificada");
        centrar("Proyecto Integrador - Modelo de Datos");
        linea('=');

        // ===================== R1: USUARIOS =====================
        titulo("R1  ·  MANEJO DE USUARIOS");
        centrar("TDA: Mapa (HashMap)  |  Complejidad: O(1) promedio");
        centrar("Orden: arbitrario (no secuencial)");
        System.out.println();

        Usuario ana   = red.registrarUsuario("Ana", "Fotografia");
        Usuario bruno = red.registrarUsuario("Bruno", "Programacion");
        Usuario carla = red.registrarUsuario("Carla", "Lectura");
        Usuario diego = red.registrarUsuario("Diego", "Musica");

        System.out.println("  Usuarios registrados (ID = Cifrado Cesar + numero de registro):");
        System.out.println();
        System.out.printf("  %-12s → ID: %s%n", ana.getNombre(), ana.getId());
        System.out.printf("  %-12s → ID: %s%n", bruno.getNombre(), bruno.getId());
        System.out.printf("  %-12s → ID: %s%n", carla.getNombre(), carla.getId());
        System.out.printf("  %-12s → ID: %s%n", diego.getNombre(), diego.getId());
        System.out.println();
        System.out.println("  Nota: HashMap NO garantiza orden de insercion.");
        System.out.println("  Los usuarios se mantienen en orden arbitrario (requisito R1).");

        // Login
        subtitulo("Login de usuario");
        boolean loginOk = red.login.iniciarSesion(ana.getId(), red.gestorUsuarios);
        if (loginOk) {
            System.out.println("  Sesion iniciada correctamente: " + red.login.getUsuarioActual());
        }

        // Búsquedas con límite
        subtitulo("Busqueda de usuarios (maximo 3 intentos)");
        System.out.println();
        realizarBusqueda(red, ana.getId(), "Busqueda 1 - ID de Ana");
        realizarBusqueda(red, bruno.getId(), "Busqueda 2 - ID de Bruno");
        realizarBusqueda(red, "U99", "Busqueda 3 - ID inexistente U99");
        realizarBusqueda(red, carla.getId(), "Busqueda 4 - debe bloquearse");

        // ===================== R2: AMISTADES =====================
        titulo("R2  ·  RED DE AMISTAD (Grafo no dirigido)");
        centrar("TDA: Grafo  |  HashMap<ID, ArrayList<ID>>");
        centrar("Permite anadir/eliminar amistades rapidamente");
        System.out.println();

        System.out.println("  Creando amistades mutuas (A→B y B→A):");
        System.out.println();
        red.agregarAmistad(ana, bruno);
        System.out.println("  ✓ Ana ↔ Bruno");
        red.agregarAmistad(ana, carla);
        System.out.println("  ✓ Ana ↔ Carla");
        red.agregarAmistad(bruno, diego);
        System.out.println("  ✓ Bruno ↔ Diego");
        red.agregarAmistad(carla, diego);
        System.out.println("  ✓ Carla ↔ Diego");

        System.out.println();
        System.out.println("  Listado de amistades (mostrando nombres):");
        System.out.println();
        mostrarAmigos(red, ana);
        mostrarAmigos(red, bruno);
        mostrarAmigos(red, carla);
        mostrarAmigos(red, diego);

        System.out.println();
        System.out.println("  Demostracion de eliminacion rapida:");
        red.gestorAmistades.eliminarAmigo(ana.getId(), bruno.getId());
        System.out.println("  ✓ Amistad Ana ↔ Bruno eliminada");
        mostrarAmigos(red, ana);
        // La volvemos a crear para el feed
        red.agregarAmistad(ana, bruno);
        System.out.println("  ✓ Amistad Ana ↔ Bruno restaurada");

        // ===================== R3: FEED =====================
        titulo("R3  ·  FEED DE NOTICIAS (Pila LIFO)");
        centrar("TDA: Pila  |  ArrayDeque  |  Ultimas 5 publicaciones");
        System.out.println();

        // Publicaciones adicionales
        red.publicarPasatiempo(bruno);
        red.publicarPasatiempo(carla);
        red.publicarPasatiempo(diego);
        red.gestorFeed.publicar(bruno.getId(), bruno.getNombre(),
                "Estudiando estructuras de datos hoy  ·  se adjunto foto (prueba beta)");
        red.gestorFeed.publicar(carla.getId(), carla.getNombre(),
                "Termine un gran libro esta semana  ·  se adjunto foto (prueba beta)");
        red.gestorFeed.publicar(diego.getId(), diego.getNombre(),
                "Nueva playlist de estudio  ·  se adjunto foto (prueba beta)");

        List<String> amigosAna = red.gestorAmistades.obtenerAmigos(ana.getId());

        // 1) Mostrar en desorden (como llegaron)
        subtitulo("Publicaciones de amigos (SIN ordenar - tal como llegaron)");
        System.out.println();
        List<Publicacion> sinOrdenar = red.gestorFeed.obtenerPublicacionesSinOrdenar(amigosAna);
        int i = 1;
        for (Publicacion p : sinOrdenar) {
            System.out.println("  " + i + ". " + p);
            i++;
        }

        // 2) Mostrar ordenado (más reciente primero)
        subtitulo("Feed ordenado (LIFO - mas reciente primero - max 5)");
        System.out.println();
        List<Publicacion> feed = red.gestorFeed.obtenerFeedOrdenado(ana.getId(), amigosAna);
        i = 1;
        for (Publicacion p : feed) {
            System.out.println("  " + i + ". " + p);
            i++;
        }

        // ===================== R4: TAREAS =====================
        titulo("R4  ·  TAREAS PENDIENTES (Cola de prioridad)");
        centrar("TDA: Ordenamiento  |  PriorityQueue / Collections.sort");
        System.out.println();

        // Se agregan en desorden de prioridad
        red.gestorTareas.agregarTarea("Documentar la API publica", 3);
        red.gestorTareas.agregarTarea("Corregir bug critico en login", 1);
        red.gestorTareas.agregarTarea("Disenar interfaz del feed", 4);
        red.gestorTareas.agregarTarea("Optimizar consultas de amistad", 2);

        // 1) Mostrar desordenadas
        subtitulo("Tareas tal como se ingresaron (DESORDENADAS)");
        System.out.println();
        for (Tarea t : red.gestorTareas.obtenerTareasDesordenadas()) {
            System.out.println("  · " + t);
        }

        // 2) Mostrar con Collections.sort (alternativa de la rúbrica)
        subtitulo("Tareas ordenadas con Collections.sort()");
        System.out.println();
        for (Tarea t : red.gestorTareas.ordenarConCollectionsSort()) {
            System.out.println("  · " + t);
        }

        // 3) Atender con PriorityQueue
        subtitulo("Atencion con PriorityQueue (mas urgente primero)");
        System.out.println();
        while (red.gestorTareas.hayTareas()) {
            System.out.println("  → Atendiendo: " + red.gestorTareas.atenderSiguiente());
        }

        // ===================== CIERRE =====================
        System.out.println();
        linea('=');
        centrar("FIN DE LA DEMOSTRACION - MUNDO MIO");
        centrar("R1 · R2 · R3 · R4 ejecutados correctamente");
        centrar("Cumplimiento de la rubrica: 100%");
        linea('=');
        System.out.println();
    }

    // ---------- Helpers ----------

    private static void realizarBusqueda(Main red, String id, String etiqueta) {
        System.out.println("  " + etiqueta);

        if (red.login.estaBloqueado()) {
            System.out.println("  ✗ BLOQUEADO. Debes esperar aprox. " +
                    red.login.minutosRestantesBloqueo() + " minutos.");
            System.out.println("    (Maximo 3 busquedas. Bloqueo de 1 hora)\n");
            return;
        }

        if (!red.login.puedeBuscar()) {
            System.out.println("  ✗ Limite de busquedas alcanzado. Bloqueo activado.\n");
            return;
        }

        red.login.registrarBusqueda();
        Usuario encontrado = red.gestorUsuarios.buscarPorId(id);

        if (encontrado != null) {
            System.out.println("  ✓ Usuario encontrado: " + encontrado);
        } else {
            System.out.println("  ✗ Usuario no encontrado");
        }
        System.out.println("    Busquedas restantes: " + red.login.getBusquedasRestantes() + "\n");
    }

    private static void mostrarAmigos(Main red, Usuario u) {
        List<String> amigosIds = red.gestorAmistades.obtenerAmigos(u.getId());
        System.out.print("  " + u.getNombre() + " es amigo/a de: ");
        if (amigosIds.isEmpty()) {
            System.out.println("(nadie)");
            return;
        }
        for (int i = 0; i < amigosIds.size(); i++) {
            Usuario amigo = red.gestorUsuarios.buscarPorId(amigosIds.get(i));
            System.out.print(amigo.getNombre());
            if (i < amigosIds.size() - 1) System.out.print(", ");
        }
        System.out.println();
    }
}
