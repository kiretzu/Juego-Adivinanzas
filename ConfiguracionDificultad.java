public class ConfiguracionDificultad {

    public static int getMin(String nivel) {
        switch (nivel.toUpperCase()) {
            case "BEGINNER":
                return 1;
            case "ADVANCED":
                return 1;
            default:
                throw new IllegalArgumentException("Nivel inválido: " + nivel);
        }
    }

    public static int getMax(String nivel) {
        switch (nivel.toUpperCase()) {
            case "BEGINNER":
                return 10;     
            case "ADVANCED":
                return 1000;   
            default:
                throw new IllegalArgumentException("Nivel inválido: " + nivel);
        }
    }
}
