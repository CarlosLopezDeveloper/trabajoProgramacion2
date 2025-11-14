public class ConsolaInteractiva {
    // Definiciones de color y formato
    public static final String RESET = "\u001B[0m";
    public static final String ROJO = "\u001B[31m";
    public static final String VERDE = "\u001B[32m";
    public static final String AZUL = "\u001B[34m";
    public static final String CIAN = "\u001B[36m";
    public static final String NEGRITA = "\u001B[1m";

    // Limpia la pantalla
    public static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    // Muestra el título del sistema
    public static void mostrarTitulo(String titulo) {
        System.out.println(AZUL + NEGRITA + "╔═══ " + titulo + " ═══╗" + RESET);
    }

    // Muestra un mensaje dentro de una caja
    public static void mostrarCaja(String contenido) {
        String[] lineas = contenido.split("\n");
        int maxLen = 0;
        for (String l : lineas) if (l.length() > maxLen) maxLen = l.length();

        System.out.println(CIAN + "┌" + "─".repeat(maxLen + 2) + "┐");
        for (String l : lineas) {
            System.out.println("│ " + l + " ".repeat(maxLen - l.length()) + " │");
        }
        System.out.println("└" + "─".repeat(maxLen + 2) + "┘" + RESET);
    }

    // Anima un texto con un retardo
    public static void animarTexto(String texto, long velocidad) {
        for (int i = 0; i < texto.length(); i++) {
            System.out.print(texto.charAt(i));
            System.out.flush();
            try {
                Thread.sleep(velocidad);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println();
    }

    // Muestra un mensaje de error
    public static void mostrarError(String mensaje) {
        System.out.println(ROJO + mensaje + RESET);
    }

    // Muestra un mensaje de bienvenida
    public static void mostrarBienvenida(String nombre) {
        mostrarCaja("¡Bienvenido, " + nombre + "!");
    }

    // Muestra el menú principal
    public static void mostrarMenu() {
        System.out.println(AZUL + "1. Ver información del sistema");
        System.out.println("2. Ver mapa de caracteres");
        System.out.println("3. Salir" + RESET);
    }

    // Muestra la información del sistema
    public static void mostrarInformacion() {
        mostrarCaja("Sistema de Gestión\nVersión 1.0\nDesarrollado por Carlos López");
    }

    // Muestra el mapa de caracteres
    public static void mostrarMapaCaracteres() {
        for (int i = 32; i < 128; i++) {
            System.out.printf("%3d: %s  ", i, (char) i);
            if ((i - 31) % 8 == 0) System.out.println();
        }
        System.out.println();
    }
}