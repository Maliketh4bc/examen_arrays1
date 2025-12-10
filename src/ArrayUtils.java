
public class ArrayUtils {

    // ==================== NIVEL BÁSICO ====================

    public static boolean validarNota(double nota) {
        if(nota >= 0 && nota <= 10) {
            return true;
        }
        return false;
    }

    public static void mostrarDatos(String[] nombres, double[] notas) {
        System.out.println("=== LISTADO DE LA CLASE ===");
        for (int i = 0; i < nombres.length; i++) {
            System.out.printf("%d. %s: %.2f%n",i+1,nombres[i],notas[i]);
        }
    }

    public static double calcularMedia(double[] notas) {
        double mediaClase = 0;
        int numNotas = 0;
        for (int i = 0; i < notas.length; i++) {
            mediaClase += notas[i];
            numNotas++;
        }
        return mediaClase/numNotas;
    }

    // ==================== NIVEL INTERMEDIO ====================

    public static double buscarMaximo(double[] notas) {
        double max = Double.MIN_VALUE;
        for (int i = 0; i < notas.length; i++) {
            max = Math.max(max, notas[i]);
        }
        return max;
    }

    public static double buscarMinimo(double[] notas) {
        double min = Double.MAX_VALUE;
        for (int i = 0; i < notas.length; i++) {
            min = Math.min(min, notas[i]);
        }
        return min;
    }

    public static int buscarPosicionNota(double[] notas, double valor) {
        for (int i = 0; i < notas.length; i++) {
            if(notas[i] == valor){
                return i;
            }
        }
        return -1;
    }

    public static int contarAprobados(double[] notas) {
        int numAprobados = 0;
        for (int i = 0; i < notas.length; i++) {
            if(notas[i] >= 5){
                numAprobados++;
            }
        }
        return numAprobados;
    }

    // ==================== NIVEL AVANZADO ====================

    public static int buscarPosicionNombre(String[] nombres, String nombre) {
        for (int i = 0; i < nombres.length; i++) {
            if(nombre.equalsIgnoreCase(nombres[i])){
                return i;
            }
        }
        return -1;
    }

    public static void ordenarBurbuja(String[] nombres, double[] notas) {
        for (int i = 0; i < notas.length; i++) {
            double auxNotas = 0;
            String auxNombres = "";
            for (int j = 0; j < notas.length-1; j++) {
                if(notas[j] > notas[j+1]){
                    auxNotas = notas[j+1];
                    notas[j+1] = notas[j];
                    notas[j] = auxNotas;

                    auxNombres = nombres[j+1];
                    nombres[j+1] = nombres[j];
                    nombres[j] = auxNombres;
                }
            }
        }
    }
}
