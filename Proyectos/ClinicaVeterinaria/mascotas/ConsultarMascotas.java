package mascotas;

import conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ConsultarMascotas {

    public void consultarPorRango(int idInicio, int idFin) {

        String sql = "SELECT * FROM mascotas WHERE id_mascota BETWEEN ? AND ?";

        try (
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
        ) {

            ps.setInt(1, idInicio);
            ps.setInt(2, idFin);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n===== MASCOTAS ENCONTRADAS =====");

            while (rs.next()) {

                System.out.println("ID: " + rs.getInt("id_mascota"));
                System.out.println("Nombre: " + rs.getString("nombre"));
                System.out.println("Tipo: " + rs.getString("tipo"));
                System.out.println("Raza: " + rs.getString("raza"));
                System.out.println("Edad: " + rs.getInt("edad"));
                System.out.println("Propietario: " + rs.getString("propietario"));
                System.out.println("--------------------------------");
            }

        } catch (Exception e) {
            System.out.println("Error al consultar mascotas: " + e.getMessage());
        }
    }
}
