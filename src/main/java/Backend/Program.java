
package Backend;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class Program {

    private int id;
    private String namaProgram;
    private String deskripsi;

    public Program() {
    }

    public Program(int id, String namaProgram, String deskripsi) {
        this.id = id;
        this.namaProgram = namaProgram;
        this.deskripsi = deskripsi;
    }

    // Getter dan Setter

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNamaProgram() {
        return namaProgram;
    }

    public void setNamaProgram(String namaProgram) {
        this.namaProgram = namaProgram;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    // Mengambil semua data program

    public static ArrayList<Program> getAll() {

        ArrayList<Program> daftar = new ArrayList<>();

        String sql = "SELECT * FROM program ORDER BY id";

        try (Connection conn = DBHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Program program = new Program();

                program.setId(rs.getInt("id"));
                program.setNamaProgram(rs.getString("nama_program"));
                program.setDeskripsi(rs.getString("deskripsi"));

                daftar.add(program);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return daftar;
    }

    // Menambahkan program

    public boolean save() {

        String sql = "INSERT INTO program (nama_program, deskripsi) "
                   + "VALUES (?, ?)";

        int hasil = DBHelper.insertQueryGetId(
            sql, namaProgram, deskripsi
        );

        if (hasil > 0) {
            this.id = hasil;
            return true;
        }

        return false;
    }

    // Mengubah program

    public boolean update() {

        String sql = "UPDATE program SET nama_program = ?, "
                   + "deskripsi = ? WHERE id = ?";

        return DBHelper.executeQuery(
            sql, namaProgram, deskripsi, id
        );
    }

    // Menghapus program

    public boolean delete() {

        String sql = "DELETE FROM program WHERE id = ?";

        return DBHelper.executeQuery(sql, id);
    }

    @Override
    public String toString() {
        return namaProgram;
    }
}
