package Backend;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DBHelper {

    // Konfigurasi database PostgreSQL
    private static final String URL =
            "jdbc:postgresql://localhost:5432/pbl_kelompok5";

    private static final String USER = "postgres";
    private static final String PASS = "akutampan3140";

    // Membuka koneksi ke database
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // Mengisi parameter query
    private static void isiParameter(PreparedStatement ps, Object... params)
            throws SQLException {

        for (int i = 0; i < params.length; i++) {
            ps.setObject(i + 1, params[i]);
        }
    }

    // INSERT dan mengambil ID yang dihasilkan database
    public static int insertQueryGetId(String sql, Object... params) {

        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            isiParameter(ps, params);
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                return rs.next() ? rs.getInt(1) : -1;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return -1;
        }
    }

    // UPDATE dan DELETE
    public static boolean executeQuery(String sql, Object... params) {

        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            isiParameter(ps, params);
            ps.executeUpdate();

            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
