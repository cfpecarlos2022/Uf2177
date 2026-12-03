package principal;

import java.util.Scanner;
import mascotas.ConsultarMascotas;
import mascotas.InsertarMascotas;
import mascotas.EliminarMascota;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ConsultarMascotas consultar = new ConsultarMascotas();
        InsertarMascotas insertar = new InsertarMascotas();
        EliminarMascota eliminar = new EliminarMascota();

        int opcion;

        do {

            System.out.println("\n=================================");
            System.out.println("      CLÍNICA VETERINARIA");
            System.out.println("=================================");
            System.out.println("1. Buscar mascotas por rango ID");
            System.out.println("2. Insertar mascota");
            System.out.println("3. Eliminar mascota");
            System.out.println("0. Salir");
            System.out.println("=================================");
            System.out.print("Seleccione una opción: ");

            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {

                case 1:

                    System.out.print("ID inicial: ");
                    int idInicio = Integer.parseInt(sc.nextLine());

                    System.out.print("ID final: ");
                    int idFin = Integer.parseInt(sc.nextLine());

                    consultar.consultarPorRango(idInicio, idFin);

                    break;

                case 2:

                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Tipo: ");
                    String tipo = sc.nextLine();

                    System.out.print("Raza: ");
                    String raza = sc.nextLine();

                    System.out.print("Edad: ");
                    int edad = Integer.parseInt(sc.nextLine());

                    System.out.print("Propietario: ");
                    String propietario = sc.nextLine();

                    insertar.insertarMascota(
                            nombre,
                            tipo,
                            raza,
                            edad,
                            propietario
                    );

                    break;

                case 3:

                    System.out.print("ID de la mascota a eliminar: ");
                    int idMascota = Integer.parseInt(sc.nextLine());

                    eliminar.eliminarMascota(idMascota);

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
