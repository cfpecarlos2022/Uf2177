package gestionalumnos;

import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class AlumnoDAO {

    // Insertar Alumno
    //1. Crear método utilizando los parámetros y throws SQLException
    public void insertarAlumno(String nombre,
            String apellidos,
            int edad,
            String curso) throws SQLException {

        //Llamamos al procedimiento almacenado
        String sql = "{CALL insertar alumno(?, ?, ?, ?)}";

        try (Connection con = Conexion.conectar(); CallableStatement cs = con.prepareCall(sql)) {

            cs.setString(1, nombre);
            cs.setString(2, apellidos);
            cs.setInt(3, edad);
            cs.setString(4, curso);

            cs.execute();
        }

    }

}
