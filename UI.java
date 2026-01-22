import java.util.Scanner;

public class UI {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Usuario usuario = new Usuario(scanner);
        Juego juego = new Juego();

        while (true) {
            int min = usuario.leerEntero("Ingrese el número mínimo: ");
            int max = usuario.leerEntero("Ingrese el número máximo: ");

            while (max <= min) {
                System.out.println("El máximo debe ser mayor que el mínimo.");
                max = usuario.leerEntero("Ingrese el número máximo: ");
            }

            juego.iniciar(min, max);

            while (true) {
                int intento = usuario.leerEntero("Ingrese un número: ");
                juego.sumarIntento();

                if (intento < min || intento > max) {
                    System.out.println("Número fuera del rango.");
                    continue;
                }

                String resultado = juego.comparar(intento);

                if (resultado.equals("MAYOR")) {
                    System.out.println("El número es mayor.");
                } else if (resultado.equals("MENOR")) {
                    System.out.println("El número es menor.");
                } else {
                    System.out.println("Correcto. Intentos: " + juego.getIntentos());
                    break;
                }
            }

            char opcion = usuario.leerOpcion("¿Desea jugar de nuevo? (Y/N): ");
            if (opcion == 'N') {
                break;
            }
        }

        scanner.close();
    }
}
