package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    // Datos de conexión con MySQL
    private static final String URL =
            "jdbc:mysql://localhost:3306/centro_formacion";

    private static final String USUARIO = "root";
    private static final String PASSWORD = "";

    // Método para establecer la conexión
    public static Connection conectar() throws SQLException {

        return DriverManager.getConnection(
                URL, USUARIO, PASSWORD
        );
    }
}
