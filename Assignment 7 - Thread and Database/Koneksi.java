import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Koneksi {
    private static final String URL = "jdbc:mysql://127.0.0.1:3306/latihan_java?serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // Isi jika MySQL menggunakan password

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}