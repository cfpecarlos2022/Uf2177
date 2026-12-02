package centroformacion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertarAlumnos {

    //1. Crear el método: Definimos un método que recibe los datos que queremos guardar
    public void insertarAlumnos(String nombre, String apellidos, String curso, int edad) {

        //2. Crear la consulta SQL
        String sql = """
                     INSERT INTO alumnos(nombre, apellidos, curso, edad) VALUES (?, ?, ?, ?)
                     """;

        //3. Abrir la conexión:  El método conectar() que pertenece a la clase Conexion devuelve conexión con la BD
        try (Connection con = Conexion.conectar(); 
                
                //3.1 Preparar la consulta: envía la consulta SQL a MySQL para prepararla.
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ps.setString(2, apellidos);
            ps.setString(3, curso);
            ps.setInt(4, edad);

            
            //4. Ejecutar la consulta
            int filas = ps.executeUpdate(); // 

            if (filas > 0) {
                System.out.println("Alumno insertado correctamente. ");
            }

        } catch (SQLException e) {
            System.out.println("Error al insertar alumno: " + e.getMessage());
        }

    }

}
