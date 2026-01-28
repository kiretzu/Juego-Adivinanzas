public class Analitica{

    // Intentos optimos
    public static int intentosOptimos(int min, int max) {
        int rango = max - min + 1;
        return (int) Math.ceil(Math.log(rango) / Math.log(2));
    }

    // Eficiencia 
    public static double eficienciaBusqueda(int min, int max, int intentosReales) {
        if (intentosReales <= 0) return 0.0;

        int opt = intentosOptimos(min, max);
        double eficiencia = ((double) opt / intentosReales) * 100.0;

        //limitar a 100%
        return Math.min(eficiencia, 100.0);
    }
}
