package principal;

import java.util.Scanner;

import mascotas.ConsultarMascotas;
import mascotas.InsertarMascotas;
import mascotas.EliminarMascota;

import clientes.ConsultarCliente;
import clientes.InsertarCliente;
import clientes.EliminarCliente;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Objetos mascotas
        ConsultarMascotas consultarMascotas = new ConsultarMascotas();
        InsertarMascotas insertarMascota = new InsertarMascotas();
        EliminarMascota eliminarMascota = new EliminarMascota();

        // Objetos clientes
        ConsultarCliente consultarCliente = new ConsultarCliente();
        InsertarCliente insertarCliente = new InsertarCliente();
        EliminarCliente eliminarCliente = new EliminarCliente();

        int opcion;

        do {

            System.out.println("\n=================================");
            System.out.println("      CLÍNICA VETERINARIA");
            System.out.println("=================================");
            System.out.println("1. Buscar mascotas por rango ID");
            System.out.println("2. Insertar mascota");
            System.out.println("3. Eliminar mascota");
            System.out.println("4. Consultar clientes");
            System.out.println("5. Insertar cliente");
            System.out.println("6. Eliminar cliente");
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

                    consultarMascotas.consultarPorRango(idInicio, idFin);

                    break;

                case 2:

                    System.out.print("Nombre: ");
                    String nombreMascota = sc.nextLine();

                    System.out.print("Tipo: ");
                    String tipo = sc.nextLine();

                    System.out.print("Raza: ");
                    String raza = sc.nextLine();

                    System.out.print("Edad: ");
                    int edad = Integer.parseInt(sc.nextLine());

                    System.out.print("Propietario: ");
                    String propietario = sc.nextLine();

                    insertarMascota.insertarMascota(
                            nombreMascota,
                            tipo,
                            raza,
                            edad,
                            propietario
                    );

                    break;

                case 3:

                    System.out.print("ID de la mascota a eliminar: ");
                    int idMascota = Integer.parseInt(sc.nextLine());

                    eliminarMascota.eliminarMascota(idMascota);

                    break;

                case 4:

                    consultarCliente.consultarClientes();

                    break;

                case 5:

                    System.out.print("Nombre: ");
                    String nombreCliente = sc.nextLine();

                    System.out.print("Apellidos: ");
                    String apellidos = sc.nextLine();

                    System.out.print("Teléfono: ");
                    String telefono = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Dirección: ");
                    String direccion = sc.nextLine();

                    insertarCliente.insertarCliente(
                            nombreCliente,
                            apellidos,
                            telefono,
                            email,
                            direccion
                    );

                    break;

                case 6:

                    System.out.print("ID del cliente a eliminar: ");
                    int idCliente = Integer.parseInt(sc.nextLine());

                    eliminarCliente.eliminarCliente(idCliente);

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
