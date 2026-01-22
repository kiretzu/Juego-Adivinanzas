import java.util.Scanner;

public class Usuario {
    private Scanner scanner;

    public Usuario(Scanner scanner) {
        this.scanner = scanner;
    }

    public int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine();

            if (esEntero(entrada)) {
                return Integer.parseInt(entrada);
            }
            System.out.println("Entrada inválida.");
        }
    }

    public char leerOpcion(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().toUpperCase();

            if (entrada.equals("Y") || entrada.equals("N")) {
                return entrada.charAt(0);
            }
            System.out.println("Opción inválida.");
        }
    }

    private boolean esEntero(String texto) {
        if (texto == null || texto.isEmpty()) return false;

        int inicio = 0;
        if (texto.charAt(0) == '-') inicio = 1;

        for (int i = inicio; i < texto.length(); i++) {
            if (!Character.isDigit(texto.charAt(i))) return false;
        }
        return true;
    }
}
