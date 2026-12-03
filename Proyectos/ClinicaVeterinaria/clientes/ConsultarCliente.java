package clientes;

import conexion.Conexion;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ConsultarCliente {

    public void consultarClientes() {

        String sql = "SELECT * FROM clientes";

        try (
            Connection con = Conexion.conectar();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
        ) {

            System.out.println("\n===== LISTADO DE CLIENTES =====");

            while (rs.next()) {

                System.out.println("ID: " + rs.getInt("id_cliente"));
                System.out.println("Nombre: " + rs.getString("nombre"));
                System.out.println("Apellidos: " + rs.getString("apellidos"));
                System.out.println("Teléfono: " + rs.getString("telefono"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("Dirección: " + rs.getString("direccion"));
                System.out.println("-----------------------------------");
            }

        } catch (Exception e) {
            System.out.println("Error al consultar clientes: " + e.getMessage());
        }
    }
}
