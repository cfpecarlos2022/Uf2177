package consultasmysql;

import java.sql.Connection;
import java.sql.DriverManager; // Utilizar solamente en este clase
import java.sql.SQLException;

public class Conexion {
    
    public static Connection conectar() throws SQLException{
        
        String url = "jdbc:mysql://localhost:3306/cafeteria_libreria";
        String usuario = "root";
        String password = "123456";
        
        return DriverManager.getConnection(url, usuario, password);
    }
    
}
