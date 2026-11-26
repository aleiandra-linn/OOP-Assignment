import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TesKoneksi {
    public static void main(String[] args) {
        String sql = "SELECT id, pesan FROM catatan";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("Terhubung ke MySQL localhost.");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " - " + rs.getString("pesan"));
            }

        } catch (SQLException e) {
            System.out.println("Koneksi gagal: " + e.getMessage());
        }
    }
}