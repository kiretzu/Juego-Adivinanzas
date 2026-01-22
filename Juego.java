import java.util.Random;

public class Juego {
    private int numeroSecreto;
    private int intentos;

    public void iniciar(int min, int max) {
        intentos = 0;
        numeroSecreto = new Random().nextInt(max - min + 1) + min;
    }

    public String comparar(int numero) {
        if (numero < numeroSecreto) return "MAYOR";
        if (numero > numeroSecreto) return "MENOR";
        return "CORRECTO";
    }

    public void sumarIntento() {
        intentos++;
    }

    public int getIntentos() {
        return intentos;
    }
}
