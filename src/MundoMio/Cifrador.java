/**
 * Cifrado César para generar IDs de usuario.
 * -------------------------------------------------
 * Desplaza cada letra un número fijo de posiciones (+3).
 * Luego agrega el número de registro al final.
 *
 * Ejemplo:
 *   Nombre: Ana   → César(+3) = Dqd  → primer usuario → Dqd1
 *   Nombre: Bruno → César(+3) = Euxqr → segundo usuario → Euxqr2
 */
public class Cifrador {

    private static final int DESPLAZAMIENTO = 3;
    private static int contadorUsuarios = 0;

    /**
     * Genera un ID único cifrado a partir del nombre.
     * Formato: [nombre cifrado César] + [número de registro]
     */
    public static String generarId(String nombre) {
        contadorUsuarios++;
        String cifrado = cifrar(nombre);
        return cifrado + contadorUsuarios;
    }

    private static String cifrar(String texto) {
        StringBuilder resultado = new StringBuilder();
        for (char c : texto.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                char nuevo = (char) ((c - base + DESPLAZAMIENTO) % 26 + base);
                resultado.append(nuevo);
            } else {
                resultado.append(c); // números o símbolos se dejan igual
            }
        }
        return resultado.toString();
    }

    public static void reiniciarContador() {
        contadorUsuarios = 0;
    }
}
