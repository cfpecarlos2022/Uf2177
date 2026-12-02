package centroformacion;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== GESTIÓN DE ALUMNOS ===");
        System.out.println("1. Insertar alumno");
        System.out.println("2. Modificar alumno");
        System.out.print("Seleccione una opción: ");

        int opcion = Integer.parseInt(sc.nextLine());

        switch (opcion) {

            case 1:

                System.out.println("\n=== INSERTAR ALUMNO ===");

                System.out.print("Nombre: ");
                String nombre = sc.nextLine();

                System.out.print("Apellidos: ");
                String apellidos = sc.nextLine();

                System.out.print("Curso: ");
                String curso = sc.nextLine();

                System.out.print("Edad: ");
                int edad = Integer.parseInt(sc.nextLine());

                InsertarAlumnos insertar = new InsertarAlumnos();
                insertar.insertarAlumnos(nombre, apellidos, curso, edad);

                break;

            case 2:

                System.out.println("\n=== MODIFICAR ALUMNO ===");

                System.out.print("ID del alumno: ");
                int id = Integer.parseInt(sc.nextLine());

                System.out.print("Nuevo nombre: ");
                nombre = sc.nextLine();

                System.out.print("Nuevos apellidos: ");
                apellidos = sc.nextLine();

                System.out.print("Nuevo curso: ");
                curso = sc.nextLine();

                System.out.print("Nueva edad: ");
                edad = Integer.parseInt(sc.nextLine());

                ModificarAlumno modificar = new ModificarAlumno();
                modificar.modificarAlumno(id, nombre, apellidos, curso, edad);

                break;

            default:
                System.out.println("Opción no válida.");
        }

        sc.close();
    }
}
