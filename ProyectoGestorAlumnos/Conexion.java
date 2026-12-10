package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class Conexion {
    
    private static final String URL ="jdbc:mysql://localhost:3306/centro_formacion";
    
     private static final String USUARIO = "root";
     private static final String PASSWORD = "123456";
     
     public static Connection conectar(){
         
         Connection conexion = null;
         
         try{
             
             conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD);
             
             System.out.println("Conexión realizada correctamente");
         }catch(SQLException e){
             
             System.out.println("Error de conexión: " + e.getMessage());
             
         }
         
         return conexion;
         
     }
     
    
}
