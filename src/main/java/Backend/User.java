
package Backend;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class User {

    private int id;
    private String nama;
    private String username;
    private String email;
    private String password;
    private String role;
    private String nisn;
    private String nip;
    private String noHp;
    private String jenisKelamin;
    private String statusAkun;

    public User() {
    }

    public User(int id, String nama, String username,
            String email, String password, String role,
            String nisn, String nip, String noHp,
            String jenisKelamin, String statusAkun) {

        this.id = id;
        this.nama = nama;
        this.username = username;
        this.email = email;
        this.password = password;
        this.role = role;
        this.nisn = nisn;
        this.nip = nip;
        this.noHp = noHp;
        this.jenisKelamin = jenisKelamin;
        this.statusAkun = statusAkun;
    }

    // Getter dan Setter

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getNisn() {
        return nisn;
    }

    public void setNisn(String nisn) {
        this.nisn = nisn;
    }

    public String getNip() {
        return nip;
    }

    public void setNip(String nip) {
        this.nip = nip;
    }

    public String getNoHp() {
        return noHp;
    }

    public void setNoHp(String noHp) {
        this.noHp = noHp;
    }

    public String getJenisKelamin() {
        return jenisKelamin;
    }

    public void setJenisKelamin(String jenisKelamin) {
        this.jenisKelamin = jenisKelamin;
    }

    public String getStatusAkun() {
        return statusAkun;
    }

    public void setStatusAkun(String statusAkun) {
        this.statusAkun = statusAkun;
    }

    // Mengambil seluruh data pengguna

    public static ArrayList<User> getAll() {

        ArrayList<User> daftar = new ArrayList<>();

        String sql = "SELECT * FROM users ORDER BY id";

        try (Connection conn = DBHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                User user = new User();

                user.setId(rs.getInt("id"));
                user.setNama(rs.getString("nama"));
                user.setUsername(rs.getString("username"));
                user.setEmail(rs.getString("email"));
                user.setPassword(rs.getString("password"));
                user.setRole(rs.getString("role"));
                user.setNisn(rs.getString("nisn"));
                user.setNip(rs.getString("nip"));
                user.setNoHp(rs.getString("no_hp"));
                user.setJenisKelamin(rs.getString("jenis_kelamin"));
                user.setStatusAkun(rs.getString("status_akun"));

                daftar.add(user);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return daftar;
    }
}