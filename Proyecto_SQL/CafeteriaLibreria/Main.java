package consultasmysql;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);
        
        int opcion;
        
        do{
            System.out.println("\n=======================");
            System.out.println("   CAFATERÍA LIBRERÍA");
            System.out.println("========================");
            System.out.println("1. Mostrar todos los productos");
            System.out.println("2. Buscar producto por ID");
            System.out.println("3. Salir");
            System.out.println("=============================");
            System.out.println("Seleccionar una opción: ");
            
            opcion = teclado.nextInt();
            
            switch(opcion){
                
                case 1:
                    ConsultaProductos.listarProductos();
                    break;
                    
                case 2:
                    System.out.println("Introduce el ID del producto: ");
                    int id = teclado.nextInt();
                    BuscarProducto.buscarProducto(id);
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
