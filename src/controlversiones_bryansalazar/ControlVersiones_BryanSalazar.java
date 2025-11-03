package controlversiones_bryansalazar;

import java.util.Scanner;

public class ControlVersiones_BryanSalazar {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("========= PROYECTO FINAL =========");
            System.out.println("Alumno: Bryan Samuel Salazar Alvarado");
            System.out.println("Carne : 7590-24-20538");
            System.out.println("==================================");
            System.out.println("1. Mostrar mensaje de bienvenida");
            System.out.println("2. Calcular promedio de 3 notas");
            System.out.println("3. Salir");
            System.out.println("4. Acerca del proyecto");
            System.out.print("Elige una opcion: ");
            opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Bienvenido al sistema de control de versiones.");
                    break;
                case 2:
                    calcularPromedio(entrada);
                    break;
                case 3:
                    System.out.println("Saliendo del programa...");
                    break;
                case 4:
                    System.out.println("Proyecto final de Control de Versiones usando Git y GitHub.");
                    System.out.println("Repositorio en GitHub: hitki21 / ControlVersiones_BryanSalazar");
                    break;
                default:
                    System.out.println("Opcion no valida.");
                    break;
            }

            System.out.println();

        } while (opcion != 3);

        entrada.close();
    }

    private static void calcularPromedio(Scanner entrada) {
        double n1 = leerNotaValida(entrada, "primera");
        double n2 = leerNotaValida(entrada, "segunda");
        double n3 = leerNotaValida(entrada, "tercera");

        double promedio = (n1 + n2 + n3) / 3.0;
        System.out.println("El promedio es: " + promedio);

        if (promedio >= 60) {
            System.out.println("Estado: Aprobado");
        } else {
            System.out.println("Estado: Reprobado");
        }
    }

    private static double leerNotaValida(Scanner entrada, String nombreNota) {
        double nota;
        do {
            System.out.print("Ingresa la " + nombreNota + " nota (0 - 100): ");
            nota = entrada.nextDouble();
            if (nota < 0 || nota > 100) {
                System.out.println("Nota invalida, debe estar entre 0 y 100.");
            }
        } while (nota < 0 || nota > 100);
        return nota;
    }
}
