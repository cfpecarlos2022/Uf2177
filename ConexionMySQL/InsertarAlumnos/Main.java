package centroformacion;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        //1.MOSTRAR TÍTULO
        System.out.println("=== INTSERTAR ALUMNO ===");

        //2.. PEDIR DATOS
        System.out.println("Nombre: ");
        String nombre = sc.nextLine();

        System.out.println("Apellidos: ");
        String apellidos = sc.nextLine();

        System.out.print("Curso: ");
        String curso = sc.nextLine();

        System.out.println("Edad: ");
        int edad = Integer.parseInt(sc.nextLine());

        //3. Crear objeto InsertarAlumnos: Gracias a este objeto podremos utilizar los métodos de esa clase.
        InsertarAlumnos insertar = new InsertarAlumnos();

        insertar.insertarAlumnos(nombre, apellidos, curso, edad);

        sc.close();

    }

}
