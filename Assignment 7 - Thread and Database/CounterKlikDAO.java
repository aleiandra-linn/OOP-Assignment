import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CounterKlikDAO {

    // CREATE + Transaction (id otomatis karena AUTO_INCREMENT)
    public int insert(String namaHari, int jumlahKlik) throws SQLException {
        String sql = "INSERT INTO log_hari (nama_hari, jumlah_klik) VALUES (?, ?)";
        try (Connection conn = Koneksi.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, namaHari);
                ps.setInt(2, jumlahKlik);
                ps.executeUpdate();

                int generatedId = -1;
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        generatedId = rs.getInt(1);
                    }
                }

                conn.commit();
                return generatedId;
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    // READ + ResultSet
    public List<String> findAll() throws SQLException {
        String sql = "SELECT id, nama_hari, jumlah_klik, diperbarui_pada FROM log_hari ORDER BY id DESC";
        List<String> rows = new ArrayList<>();

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String hari = rs.getString("nama_hari");
                int jumlah = rs.getInt("jumlah_klik");
                rows.add(id + " | " + hari + " | " + jumlah);
            }
        }
        return rows;
    }

    // UPDATE + Transaction
    public int updateJumlahKlik(int id, int jumlahBaru) throws SQLException {
        String sql = "UPDATE log_hari SET jumlah_klik = ? WHERE id = ?";
        try (Connection conn = Koneksi.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, jumlahBaru);
                ps.setInt(2, id);
                int rows = ps.executeUpdate();
                conn.commit();
                return rows;
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    // DELETE + Transaction
    public int deleteById(int id) throws SQLException {
        String sql = "DELETE FROM log_hari WHERE id = ?";
        try (Connection conn = Koneksi.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                int rows = ps.executeUpdate();
                conn.commit();
                return rows;
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }
}