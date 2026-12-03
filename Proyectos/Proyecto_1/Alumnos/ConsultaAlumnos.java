package alumnos;

import conexion.Conexion;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ConsultaAlumnos {

    public static void listarAlumnos() {

        String sql = "SELECT * FROM alumnos";

        try {

            Connection con = Conexion.conectar();

            Statement stmt = con.createStatement();

            ResultSet resultado = stmt.executeQuery(sql);

            while (resultado.next()) {

                System.out.println(
                        "ID: " + resultado.getInt("id")
                );

                System.out.println(
                        "Nombre: " + resultado.getString("nombre")
                );

                System.out.println(
                        "Apellidos: " + resultado.getString("apellidos")
                );

                System.out.println(
                        "Edad: " + resultado.getInt("edad")
                );

                System.out.println(
                        "Curso: " + resultado.getString("curso")
                );

                System.out.println("----------------------");
            }

            resultado.close();
            stmt.close();
            con.close();

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
