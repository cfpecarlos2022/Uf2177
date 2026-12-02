package centroformacion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ModificarAlumno {

    public void modificarAlumno(int id, String nombre, String apellidos, String curso, int edad) {

        String sql = """
                     UPDATE alumnos
                     SET nombre = ?, apellidos = ?, curso = ?, edad = ?
                     WHERE id = ?
                     """;

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ps.setString(2, apellidos);
            ps.setString(3, curso);
            ps.setInt(4, edad);
            ps.setInt(5, id);

            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("Alumno modificado correctamente.");
            } else {
                System.out.println("No existe ningún alumno con ese ID.");
            }

        } catch (SQLException e) {
            System.out.println("Error al modificar el alumno: " + e.getMessage());
        }
    }
}
