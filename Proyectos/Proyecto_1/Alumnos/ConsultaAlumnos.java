package alumnos;

import conexion.Conexion;


// Importamos las clases JDBC
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ConsultaAlumnos {

    //Método para mostrar todos los alumnos
    public static void listarAlumnos() {

        // Consulta SQL
        String sql = "SELECT * FROM alumnos";

        try {

            // BLOQUE 1: Conectamos con MySQL
            Connection con = Conexion.conectar();

            // BLOQUE 2: Creamos el Statement
            Statement stmt = con.createStatement();

            // BLOQUE 3: Ejecutamos la consulta
            ResultSet resultado = stmt.executeQuery(sql); // BLOQUE 4: Recorremos los resultados
            while (resultado.next()) {

                System.out.println(
                        "ID: " + resultado.getInt("id_alumno")
                );

                System.out.println(
                        "Nombre: " + resultado.getString("nombre")
                );

                System.out.println(
                        "Edad: " + resultado.getInt("edad")
                );

                System.out.println(
                        "Ciudad: " + resultado.getString("ciudad")
                );

                System.out.println(
                        "Nota: " + resultado.getBigDecimal("nota")
                );

                System.out.println(
                        "Situación: " + resultado.getString("situacion")
                );

                System.out.println("----------------------");

            }
            
             // Cerramos los recursos
             resultado.close();
            stmt.close();
            con.close();
        }catch (SQLException e){
            System.out.println("Error: " + e.getLocalizedMessage());
        }

    }

}
