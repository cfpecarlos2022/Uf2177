package consultasmysql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    public static Connection conectar() throws SQLException {

        String url = "jdbc:mysql://localhost:3306/centro_formacion";
        String usuario = "root";
        String password = "123456";
        
        return DriverManager.getConnection(url, usuario, password);

    }

}
