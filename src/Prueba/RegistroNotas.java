package Prueba;
import java.util.Scanner;

public class RegistroNotas {
    public static void main(String[] args) {

        // Inicializamos el Scanner para leer la entrada del usuario
        Scanner scanner = new Scanner(System.in);

        int numAsignaturas;

        // --- VALIDACIÓN DE NÚMERO DE ASIGNATURAS ---

        // Pedir num asiganturas
        do {
            System.out.print("Introduce el número de asignaturas (entre 1 y 10): ");

            // Verificamos si lo que introduce el usuario es un número entero
            while (!scanner.hasNextInt()) {
                System.out.println("¡Eso no es un número válido!");
                scanner.next(); // Limpiamos el buffer del scanner
                System.out.print("Introduce el número de asignaturas (entre 1 y 10): ");
            }

            numAsignaturas = scanner.nextInt();

            if (numAsignaturas < 1 || numAsignaturas > 10) {
                System.out.println("Error: El número de asignaturas debe ser mínimo 1 y máximo 10.");
            }

        } while (numAsignaturas < 1 || numAsignaturas > 10);


        // Creamos un array para guardar las notas y variables para los cálculos
        double[] notas = new double[numAsignaturas];
        double sumaNotas = 0;
        int contadorSuspensos = 0;

        // --- PEDIR NOTAS UNA A UNA ---
        System.out.println("\n--- Introduce las notas ---");

        for (int i = 0; i < numAsignaturas; i++) {
            double notaActual;

            // Bucle do-while para validar que la nota esté entre 0 y 10
            do {
                System.out.print("Nota para la asignatura " + (i + 1) + ": ");

                // Validación para evitar errores si meten texto en vez de números
                while (!scanner.hasNextDouble()) {
                    System.out.println("Por favor, introduce un número decimal válido (ej: 7.5).");
                    scanner.next();
                    System.out.print("Nota para la asignatura " + (i + 1) + ": ");
                }

                notaActual = scanner.nextDouble();

                if (notaActual < 0 || notaActual > 10) {
                    System.out.println("Error: La nota debe estar entre 0 y 10.");
                }

            } while (notaActual < 0 || notaActual > 10);

            // Guardamos la nota validada en el array
            notas[i] = notaActual;

            // Sumamos la nota al total
            sumaNotas += notaActual;

            // Comprobamos si es suspenso (consideramos suspenso nota menor a 5.0)
            if (notaActual < 5.0) {
                contadorSuspensos++;
            }
        }

        // --- CÁLCULOS Y RESULTADOS ---

        double media = sumaNotas / numAsignaturas;

        // Mostrar lista de notas
        System.out.print("\nEstas son tus notas: ");
        for (int i = 0; i < numAsignaturas; i++) {
            System.out.print(notas[i]);
            // Añadimos una coma si no es la última nota
            if (i < numAsignaturas - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(); // Salto de línea estético

        // Mostrar cálculos
        // Usamos printf para redondear la media a 2 decimales si fuera necesario,
        // o simplemente println si queremos ver todos los decimales.
        System.out.println("Nota media: " + media);
        System.out.println("Asignaturas suspensas: " + contadorSuspensos);

        // Determinar si aprobó el curso
        // Criterio: Se aprueba si la media es >= 5.0 (independientemente de los suspensos individuales en este ejemplo simple)
        if (media >= 5.0) {
            System.out.println("Resultado final: APROBADO");
        } else {
            System.out.println("Resultado final: SUSPENSO");
        }

        scanner.close();
    }
}
