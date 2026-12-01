package consultasmysql;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BuscarProducto {
    
    //CONSULTA 2: BUSCAR PRODUCTO POR ID
    public static void buscarProducto(int id){
        
        String sql="SELECT id_producto, nombre, precio, stock, autor FROM productos WHERE id_prducto" + id;
        
        try{
            
            Connection conexion = Conexion.conectar();
            Statement stmt = conexion.createStatement();
            ResultSet resultado = stmt.executeQuery(sql);
            
            if(resultado.next()){
                
                System.out.println("\n--- PRODUCTO ENCONTRADO ---");
                
                System.out.println("---------------------------------");
                System.out.println("ID: " + resultado.getInt("id_producto"));
                System.out.println("Nombre: " + resultado.getString("nombre"));
                System.out.println("Precio: " + resultado.getDouble("precio") + " euros");
                System.out.println("Stock: " + resultado.getInt("stock"));
                System.out.println("Autor: " + resultado.getString("autor"));
                
            }else{
                System.out.println("No existe ningún producto con ese ID");
                
            }
            
            resultado.close();
            stmt.close();
            conexion.close();
        }catch (SQLException e){
            System.out.println("Error: " + e.getMessage());
        }
        
    }
    
}
