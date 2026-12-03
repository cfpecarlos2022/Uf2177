package principal;

import alumnos.ConsultaAlumnos;
import alumnos.InsertarAlumnos;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcion;

        do {

            System.out.println("\n=== CENTRO DE FORMACIÓN ===");
            System.out.println("1. Insertar alumno");
            System.out.println("2. Listar alumnos");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {

                case 1:

                    System.out.println("\n--- Nuevo Alumno ---");

                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Apellidos: ");
                    String apellidos = sc.nextLine();

                    System.out.print("Edad: ");
                    int edad = Integer.parseInt(sc.nextLine());

                    System.out.print("Curso: ");
                    String curso = sc.nextLine();

                    InsertarAlumnos.insertarAlumno(
                            nombre,
                            apellidos,
                            edad,
                            curso
                    );

                    break;

                case 2:

                    System.out.println("\n--- Listado de Alumnos ---");
                    ConsultaAlumnos.listarAlumnos();

                    break;

                case 0:

                    System.out.println("Programa finalizado.");

                    break;

                default:

                    System.out.println("Opción no válida.");

            }

        } while (opcion != 0);

        sc.close();
    }
}
