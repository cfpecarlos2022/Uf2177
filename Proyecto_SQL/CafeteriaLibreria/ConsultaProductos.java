package consultasmysql;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ConsultaProductos {

    // CONSULTA 1: MOSTRAR TODOS LOS PRODUCTOS
    //BLOQUE 1: CREAR EL MÉTODO
    public static void listarProductos() {

        //BLOQUE 2: CREAR LA CONSULTA SQL
        String sql = "SELECT id_producto, nombre, precio, stock, autor FROM productos";

        //BLOQUE 3: CONECTAR Y EJECUTAR LA CONSULA
        // try permite controlar posibles errores durante la ejecución.
        try {

            Connection conexion = Conexion.conectar();
            Statement stmt = conexion.createStatement();
            ResultSet resultado = stmt.executeQuery(sql);

            //BLOQUE 4: RECUPERAR Y MOSTRAR LOS DATOS
            System.out.println("LISTADO DE PRODUCTOS");

            while (resultado.next()) {

                int id = resultado.getInt("Id_producto");
                String nombre = resultado.getString("nombre");
                double precio = resultado.getDouble("precio");
                int stock = resultado.getInt("stock");
                String autor = resultado.getString("autor");

                System.out.println("-------------------------");
                System.out.println("ID: " + id);
                System.out.println("Nombre: " + nombre);
                System.out.println("Precio: " + precio + " euros");
                System.out.println("Stock: " + stock);
                System.out.println("Autor: " + autor);
            }

            //BLOQUE 5: CERRAR LOS RECURSOS
            resultado.close();
            stmt.close();
            conexion.close();
            
            //BLOQUE 6: CONTROLAR LOS ERRORES
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

}
