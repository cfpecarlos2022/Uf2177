
package insertarcliente;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.CallableStatement; //Librería: para ejecutar procesos almacenados

public class InsertarCliente {

    public static void main(String[] args) {

        //Paso 1: Creamos la conexión
        String url = "jdbc:mysql://localhost:3306/tienda";
        String usuario = "root";
        String password = "123456";

        
        try {

            // Conectar con MySQL
            Connection conexion = DriverManager.getConnection(
                url, usuario, password
            );

            System.out.println("Conexión correcta.");

            // Llamar al procedimiento almacenado
            CallableStatement sentencia =
                conexion.prepareCall("CALL registrar_cliente(?,?)");

            sentencia.setString(1, "Juan Pérez");
            sentencia.setString(2, "juan@gmail.com");

            // Ejecutar procedimiento
            sentencia.execute();

            System.out.println("Cliente registrado correctamente");

            sentencia.close();
            conexion.close();

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
