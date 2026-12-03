package mascotas;

import conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class EliminarMascota {

    public void eliminarMascota(int idMascota) {

        String sql = "DELETE FROM mascotas WHERE id_mascota = ?";

        try (
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
        ) {

            ps.setInt(1, idMascota);

            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("Mascota eliminada correctamente.");
            } else {
                System.out.println("No existe ninguna mascota con ese ID.");
            }

        } catch (SQLException e) {
            System.out.println("Error al eliminar mascota: " + e.getMessage());
        }
    }
}
