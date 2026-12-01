
package consultasmysql;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BuscarAlumno {
    
     // CONSULTA 2: BUSCAR ALUMNO POR ID
    public static void buscarAlumno(int id){
        
        String sql= "SELECT id, nombre, edad, curso FROM alumnos WHERE id = " + id;
        
        try{
            
             Connection conexion = Conexion.conectar();

            Statement stmt = conexion.createStatement();

            ResultSet resultado = stmt.executeQuery(sql);

            if(resultado.next()){
                
                System.out.println("--- ALUMNO ENCONTRADO ---");
                System.out.println("-------------------------");
                System.out.println("ID: " + resultado.getInt("id") );
                String nombre = resultado.getString("nombre");
                int edad = resultado.getInt("edad");
                String curso = resultado.getString("curso");
            }else{
                
                System.out.println("No existe ningun alumno con ese ID");
            }
            
            resultado.close();
            stmt.close();
            conexion.close();
        }catch(SQLException e){
            System.out.println("Error: " + e.getMessage());
        }
        
    }
    
    
    
}
