package consultasmysql;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ConsultaEmpleados {

    // CONSULTA: MOSTRAR EMPLEADOS POR ROL
    public static void listarEmpleadosPorRol(String rol) {

        String sql = "SELECT id_empleado, nombre, rol "
                   + "FROM empleados "
                   + "WHERE rol = '" + rol + "'";

        try {

            Connection conexion = Conexion.conectar();
            Statement stmt = conexion.createStatement();
            ResultSet resultado = stmt.executeQuery(sql); // executeQuery(sql) --> Ejecuta una consulta SQL de tipo SELECT.

            System.out.println("\nLISTADO DE EMPLEADOS CON ROL: " + rol);

            while (resultado.next()) {

                int id = resultado.getInt("id_empleado");
                String nombre = resultado.getString("nombre");
                String puesto = resultado.getString("rol");

                System.out.println("-------------------------");
                System.out.println("ID: " + id);
                System.out.println("Nombre: " + nombre);
                System.out.println("Rol: " + puesto);
            }

            resultado.close();
            stmt.close();
            conexion.close();

        } catch (SQLException e) {

            System.out.println("Error: " + e.getMessage());

        }
    }
}
