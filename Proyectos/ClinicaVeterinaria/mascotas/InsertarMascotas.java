package mascotas;

import conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertarMascotas {

    public void insertarMascota(String nombre,
                                String tipo,
                                String raza,
                                int edad,
                                String propietario) {

        String sql = "INSERT INTO mascotas "
                + "(nombre, tipo, raza, edad, propietario) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
        ) {

            ps.setString(1, nombre);
            ps.setString(2, tipo);
            ps.setString(3, raza);
            ps.setInt(4, edad);
            ps.setString(5, propietario);

            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("Mascota insertada correctamente.");
            }

        } catch (SQLException e) {
            System.out.println("Error al insertar mascota: " + e.getMessage());
        }
    }
}
