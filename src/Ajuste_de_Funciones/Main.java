package Ajuste_de_Funciones;

public class Main {
    public static void main(String[] args) {
        // Conjunto de datos de prueba (x, y)
        double[] x = {1.0, 2.0, 3.0, 4.0, 5.0};
        double[] y = {2.1, 4.0, 5.9, 8.1, 10.0};

        double[] resultados = RegresionLineal.calcularMinimosCuadrados(x, y);

        double beta0 = resultados[0];
        double beta1 = resultados[1];
        double xPrediccion = 6.0;
        double yPredicho = RegresionLineal.predecir(beta0, beta1, xPrediccion);

        System.out.println("\n--- PREDICCIÓN ---");
        System.out.printf("Para X = %.2f -> Y estimada = %.4f%n", xPrediccion, yPredicho);
    }
}