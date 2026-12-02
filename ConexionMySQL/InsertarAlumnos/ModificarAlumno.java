package centroformacion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ModificarAlumno {
    
    //1. Crear el método
    public void modificarAlumno(int idAlumno, String nombre, String apellidos, String curso, int edad ){
        
        String sql= """
                    UPDATE alumnos
                    SET nombre =?, apellidos=?, curso=?, edad=? WHERE id_alumno=?
                    """;
        
        try (Connection con = Conexion.conectar(); 
                
                //3.1 Preparar la consulta: envía la consulta SQL a MySQL para prepararla.
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ps.setString(2, apellidos);
            ps.setString(3, curso);
            ps.setInt(4, edad);
            ps.setInt(5, idAlumno);
            
            int filas = ps.executeUpdate();
            
            if (filas > 0){
                    System.out.println("Alumno modificado correctamente");
                }else{System.out.println("No existe ningún alumno con ese ID.");
        }
        
        
    }catch (SQLException e){
            System.out.println("Error al modificar el alumno: " + e.getMessage());
    }
    
}
    
}
