import java.util.Scanner;
public class App {
    
    static Scanner sc = new Scanner(System.in);
    static final int NUM_ALUMNOS = 10;
    static String[] nombres = new String[NUM_ALUMNOS];
    static double[] notas = new double[NUM_ALUMNOS];
    static boolean datosIntroducidos = false;

    public static void main(String[] args) {
        int opcion;
        
        do {
            mostrarMenu();
            opcion = leerEntero("Elige una opción: ");
            System.out.println();
            
            switch (opcion) {
                case 1:
                    introducirDatos();
                    break;
                case 2:
                    mostrarDatos();
                    break;
                case 3:
                    calcularMedia();
                    break;
                case 4:
                    mostrarMaximoMinimo();
                    break;
                case 5:
                    contarAprobadosSuspensos();
                    break;
                case 6:
                    buscarAlumno();
                    break;
                case 7:
                    modificarNota();
                    break;
                case 8:
                    ordenarPorNota();
                    break;
                case 0:
                    System.out.println("¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida");
            }
            
            System.out.println();
        } while (opcion != 0);
        
        sc.close();
    }

    public static void mostrarMenu() {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║     GESTOR DE NOTAS DE CLASE           ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.println("║  1. Introducir alumnos y notas         ║");
        System.out.println("║  2. Mostrar todos los datos            ║");
        System.out.println("║  3. Calcular nota media                ║");
        System.out.println("║  4. Mostrar nota máxima y mínima       ║");
        System.out.println("║  5. Contar aprobados y suspensos       ║");
        System.out.println("║  6. Buscar alumno por nombre           ║");
        System.out.println("║  7. Modificar nota de un alumno        ║");
        System.out.println("║  8. Ordenar por nota (menor a mayor)   ║");
        System.out.println("║  0. Salir                              ║");
        System.out.println("╚════════════════════════════════════════╝");
    }

    public static int leerEntero(String mensaje) {
        System.out.print(mensaje);
        while (!sc.hasNextInt()) {
            System.out.println("Error: Introduce un número entero");
            sc.next();
            System.out.print(mensaje);
        }
        return sc.nextInt();
    }

    public static double leerDouble(String mensaje) {
        System.out.print(mensaje);
        while (!sc.hasNextDouble()) {
            System.out.println("Error: Introduce un número válido");
            sc.next();
            System.out.print(mensaje);
        }
        return sc.nextDouble();
    }

    public static String leerString(String mensaje) {
        System.out.print(mensaje);
        return sc.next();
    }

    public static boolean comprobarDatosIntroducidos() {
        if (!datosIntroducidos) {
            System.out.println("Error: Primero debes introducir los datos (opción 1)");
            return false;
        }
        return true;
    }

    // ==================== NIVEL BÁSICO ====================

    public static void introducirDatos() {
        String nombre = "";
        double nota = 0;
        for (int i = 0; i < nombres.length; i++) {
            System.out.printf("--- Alumno %d ---%n",i+1);
            nombre = leerString("Nombre: ");
            nombres[i] = nombre;
            do {
                nota = leerDouble("Nota: ");
                notas[i] = nota;
            } while (ArrayUtils.validarNota(nota) == false);
            System.out.println();
        }
        datosIntroducidos = true;
        if(datosIntroducidos) System.out.println("Datos introducidos correctamente");
    }

    public static void mostrarDatos() {
        if (!comprobarDatosIntroducidos()) return;

        ArrayUtils.mostrarDatos(nombres, notas);
    }

    public static void calcularMedia() {
        if (!comprobarDatosIntroducidos()) return;

        double media = ArrayUtils.calcularMedia(notas);
        System.out.printf("La nota media de la clase es: %.2f", media);
    }

    // ==================== NIVEL INTERMEDIO ====================

    public static void mostrarMaximoMinimo() {
        if (!comprobarDatosIntroducidos()) return;

        double max = ArrayUtils.buscarMaximo(notas);
        int posicion = 0;
        for (int i = 0; i < notas.length; i++) {
            if(notas[i] == max){
                posicion = i;
            }
        }
        System.out.printf("Nota máxima: %.2f (%s)%n", notas[posicion], nombres[posicion]);

        double min = ArrayUtils.buscarMinimo(notas);
        for (int i = 0; i < notas.length; i++) {
            if(notas[i] == min){
                posicion = i;
            }
        }
        System.out.printf("Nota mínima: %.2f (%s)%n", notas[posicion], nombres[posicion]);
    }

    public static void contarAprobadosSuspensos() {
        if (!comprobarDatosIntroducidos()) return;
        
        int aprobados = ArrayUtils.contarAprobados(notas);
        int suspensos = 10 - aprobados;
        double porcentajeAprobado =  aprobados*10;
        System.out.printf("Aprobados: %d%n", aprobados);
        System.out.printf("Suspensos: %d%n", suspensos);
        System.out.printf("Porcentaje de aprobados: %f%n", porcentajeAprobado);
    }

    // ==================== NIVEL AVANZADO ====================

    public static void buscarAlumno() {
        if (!comprobarDatosIntroducidos()) return;
        
        String nombreABuscar = leerString("Introduce el nombre a buscar: ");

        int posicion = ArrayUtils.buscarPosicionNombre(nombres, nombreABuscar);
        if(posicion == -1){
            System.out.printf("El alumno '%s' no existe en la clase", nombreABuscar);
        }else{
            System.out.printf("Alumno encontrado: %s con nota %.2f",nombres[posicion],notas[posicion]);
        }
    }

    public static void modificarNota() {
        if (!comprobarDatosIntroducidos()) return;
        
        String nombreABuscar = leerString("Introduce el nombre a buscar: ");

        int posicion = ArrayUtils.buscarPosicionNombre(nombres, nombreABuscar);

        if(posicion == -1){
            System.out.printf("El alumno '%s' no existe en la clase", nombreABuscar);
        }else{
            double nuevaNota = leerDouble("Introduce la nueva nota: ");
            double antiguaNota = notas[posicion];
            notas[posicion] = nuevaNota;

            System.out.printf("Nota de %s modificada: %.2f --> %.2f%n", nombres[posicion], antiguaNota, nuevaNota);
        }
    }

    public static void ordenarPorNota() {
        if (!comprobarDatosIntroducidos()) return;
        
        System.out.println("Datos ordenados por nota(de menor a mayor): ");
        ArrayUtils.ordenarBurbuja(nombres, notas);
        mostrarDatos();
    }
}
