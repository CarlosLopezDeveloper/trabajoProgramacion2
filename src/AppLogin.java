import java.util.Scanner;

public class AppLogin {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ConsolaInteractiva.limpiarPantalla();
        ConsolaInteractiva.mostrarTitulo("Sistema de Inicio de Sesión");

        // Animar texto de inicialización
        ConsolaInteractiva.animarTexto("Inicializando entorno visual...", 100);

        // Simular carga
        ConsolaInteractiva.animarTexto("Cargando...", 100);
        System.out.print("[");
        for (int i = 0; i < 20; i++) {
            try {
                Thread.sleep(100);
                System.out.print("█");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("] ✓");

        // Solicitar credenciales
        final String USUARIO_VALIDO = "Carlos Lopez";
        final String CONTRASENA_VALIDO = "roldanillo";
        int intentos = 0;
        boolean autenticado = false;

        while (intentos < 3 && !autenticado) {
            System.out.print("Ingrese nombre de usuario: ");
            String usuario = scanner.nextLine();
            System.out.print("Ingrese contraseña: ");
            String contrasena = scanner.nextLine();

            if (usuario.equals(USUARIO_VALIDO) && contrasena.equals(CONTRASENA_VALIDO)) {
                autenticado = true;
                ConsolaInteractiva.mostrarBienvenida(usuario);
                break;
            } else {
                intentos++;
                ConsolaInteractiva.mostrarError("Credenciales incorrectas. Intentos restantes: " + (3 - intentos));
            }
        }

        if (!autenticado) {
            ConsolaInteractiva.mostrarError("Sistema bloqueado tras 3 intentos. Fin del programa.");
        } else {
            boolean salir = false;
            while (!salir) {
                ConsolaInteractiva.mostrarMenu();
                System.out.print("Seleccione una opción: ");
                String opcion = scanner.nextLine();

                switch (opcion) {
                    case "1":
                        ConsolaInteractiva.mostrarInformacion();
                        break;
                    case "2":
                        ConsolaInteractiva.mostrarMapaCaracteres();
                        break;
                    case "3":
                        salir = true;
                        break;
                    default:
                        ConsolaInteractiva.mostrarError("Opción no válida. Intente de nuevo.");
                }
            }
        }

        scanner.close();
    }
}