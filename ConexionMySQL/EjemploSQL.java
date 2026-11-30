
package consultaalumnos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ConsultaAlumnos {

    public static void main(String[] args) {

        // Datos de conexión
        String url = "jdbc:mysql://localhost:3306/centro_formacion";
        String usuario = "root";
        String password = "123456";

        // Consulta SQL
        String sql = "SELECT id, nombre, edad, curso FROM alumnos";

        try {

            // Conectar con MySQL
            Connection conexion = DriverManager.getConnection(url, usuario, password);

            // Crear Statement
            Statement stmt = conexion.createStatement();

            // Ejecutar consulta
            ResultSet resultado = stmt.executeQuery(sql);

            System.out.println("LISTADO DE ALUMNOS");

            // Recorrer los registros
            while (resultado.next()) {

                int id = resultado.getInt("id");
                String nombre = resultado.getString("nombre");
                int edad = resultado.getInt("edad");
                String curso = resultado.getString("curso");

                System.out.println("----------------------");
                System.out.println("ID: " + id);
                System.out.println("Nombre: " + nombre);
                System.out.println("Edad: " + edad);
                System.out.println("Curso: " + curso);
            }

            // Cerrar recursos
            resultado.close();
            stmt.close();
            conexion.close();

        } catch (SQLException e) {

            System.out.println("Error: " + e.getMessage());

        }
    }
}
