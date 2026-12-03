package clientes;

import conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertarCliente {

    public void insertarCliente(String nombre,
                                String apellidos,
                                String telefono,
                                String email,
                                String direccion) {

        String sql = "INSERT INTO clientes "
                + "(nombre, apellidos, telefono, email, direccion) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
        ) {

            ps.setString(1, nombre);
            ps.setString(2, apellidos);
            ps.setString(3, telefono);
            ps.setString(4, email);
            ps.setString(5, direccion);

            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("Cliente insertado correctamente.");
            }

        } catch (SQLException e) {
            System.out.println("Error al insertar cliente: " + e.getMessage());
        }
    }
}
