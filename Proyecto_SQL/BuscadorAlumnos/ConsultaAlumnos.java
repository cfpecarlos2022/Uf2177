package consultasmysql;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ConsultaAlumnos {

    //CONSULTA 1: MOSTRAR TODOS LOS ALUMNOS
    public static void listarAlumnos() {

        String sql = "SELECT id, nombre, edad, curso FROM alumnos";

        try {

            Connection conexion = Conexion.conectar();

            Statement stmt = conexion.createStatement();

            ResultSet resultado = stmt.executeQuery(sql);

            System.out.println("--- LISTADO DE ALUMNOS ---");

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
            resultado.close();
            stmt.close();
            conexion.close();
        }catch (SQLException e){
            
            System.out.println("Error: " + e.getMessage());
            

    }

            
    }
}
