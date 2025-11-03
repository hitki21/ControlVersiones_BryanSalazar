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
                default:
                    System.out.println("Opcion no valida.");
                    case 4:
    System.out.println("Proyecto final de Control de Versiones usando Git y GitHub.");
    System.out.println("Repositorio en GitHub: hitki21 / ControlVersiones_BryanSalazar");
    break;

            }

            System.out.println();

        } while (opcion != 3);

        entrada.close();
    }

    private static void calcularPromedio(Scanner entrada) {
        System.out.print("Ingresa la primera nota: ");
        double n1 = entrada.nextDouble();
        System.out.print("Ingresa la segunda nota: ");
        double n2 = entrada.nextDouble();
        System.out.print("Ingresa la tercera nota: ");
        double n3 = entrada.nextDouble();

        double promedio = (n1 + n2 + n3) / 3.0;
        System.out.println("El promedio es: " + promedio);

        if (promedio >= 60) {
            System.out.println("Estado: Aprobado");
        } else {
            System.out.println("Estado: Reprobado");
        }
    }
}
