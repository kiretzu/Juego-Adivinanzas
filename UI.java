import java.util.Scanner;

public class UI {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Usuario usuario = new Usuario(scanner);
        Juego juego = new Juego();
        ConfiguracionDificultad config = new ConfiguracionDificultad();

        while (true) {
            System.out.println("Seleccione dificultad:");
            System.out.println("1) Principiante (BEGINNER)");
            System.out.println("2) Avanzado (ADVANCED)");

            int opcionNivel;
            do {
                opcionNivel = usuario.leerEntero("Opción (1-2): ");
            } while (opcionNivel != 1 && opcionNivel != 2);

            String nivel = (opcionNivel == 2) ? "ADVANCED" : "BEGINNER";

            int min = ConfiguracionDificultad.getMin(nivel);
            int max = ConfiguracionDificultad.getMax(nivel);

            System.out.println("Rango configurado: " + min + " - " + max);

            juego.iniciar(min, max);

            long inicio = System.currentTimeMillis();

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

            long fin = System.currentTimeMillis();
            long tiempoTotal = fin - inicio;
            System.out.println("Tiempo total en milisegundos: " + tiempoTotal);
int intentosReales = juego.getIntentos();
int opt = Analitica.intentosOptimos(min, max);
double ef = Analitica.eficienciaBusqueda(min, max, intentosReales);

System.out.println("Intentos óptimos (teóricos): " + opt);
System.out.printf("Eficiencia de búsqueda: %.2f%%\n", ef);

            char opcion = usuario.leerOpcion("¿Desea jugar de nuevo? (Y/N): ");
            if (opcion == 'N') {
                break;
            }
        }

        scanner.close();
    }
}
