package gestionalumnos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    public static Connection conectar() {

        Connection con = null;

        try {

            String url = "jdbc:mysql://localhost:3306/centro_formacion";
            String usuario = "root";
            String password = "123456";
            
            con = DriverManager.getConnection(url, usuario, password);
            
            System.out.println("Conexión correcta");

        }catch (SQLException e){
            
            System.out.println("Error: " + e.getMessage());
        }

        return con;
    }

}
