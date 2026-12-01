package consultasmysql;

import java.util.Scanner;


public class Main {
    
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        int opcion;
        
        do{
            
            System.out.println("-------------------------");
            System.out.println("****CENTRO FORMACIÓN****");
            System.out.println("1. Mostrar todos los alumnos");
            System.out.println("2. Buscar alumno por ID");
            System.out.println("3. Salir");
            System.out.println("============================");
            System.out.println("Selecciona una opción: ");
            
            opcion = teclado.nextInt();
            
            switch (opcion){
                
                case 1:
                    ConsultaAlumnos.listarAlumnos();
                    break;
                    
                case 2:
                    System.out.println("Introduce el ID del alumno/a: ");
                    int id = teclado.nextInt();
                    BuscarAlumno.buscarAlumno(id);
                    break;
                    
                case 3:
                    System.out.println("Saliendo del programa...");
                    break;
                    
                default:
                    System.out.println("Opción no válida");
                    
            }
            
        }while (opcion!=3);
            
                teclado.close();
        
    }
    
}
