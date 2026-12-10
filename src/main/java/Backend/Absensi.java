
package Backend;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class Absensi {

    private int id;
    private int pesertaId;
    private int programId;
    private java.sql.Date tanggal;
    private String status;
    private java.sql.Timestamp waktuMasuk;
    private java.sql.Timestamp waktuKeluar;
    private String keterangan;

    public Absensi() {
    }

    public Absensi(int id, int pesertaId, int programId,
            java.sql.Date tanggal, String status) {

        this.id = id;
        this.pesertaId = pesertaId;
        this.programId = programId;
        this.tanggal = tanggal;
        this.status = status;
    }

    // Getter dan Setter

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getPesertaId() {
        return pesertaId;
    }

    public void setPesertaId(int pesertaId) {
        this.pesertaId = pesertaId;
    }

    public int getProgramId() {
        return programId;
    }

    public void setProgramId(int programId) {
        this.programId = programId;
    }

    public java.sql.Date getTanggal() {
        return tanggal;
    }

    public void setTanggal(java.sql.Date tanggal) {
        this.tanggal = tanggal;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public java.sql.Timestamp getWaktuMasuk() {
        return waktuMasuk;
    }

    public void setWaktuMasuk(java.sql.Timestamp waktuMasuk) {
        this.waktuMasuk = waktuMasuk;
    }

    public java.sql.Timestamp getWaktuKeluar() {
        return waktuKeluar;
    }

    public void setWaktuKeluar(java.sql.Timestamp waktuKeluar) {
        this.waktuKeluar = waktuKeluar;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

    // Mengambil semua data absensi

    public static ArrayList<Absensi> getAll() {

        ArrayList<Absensi> daftar = new ArrayList<>();

        String sql = "SELECT * FROM absensi ORDER BY id";

        try (Connection conn = DBHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Absensi absensi = new Absensi();

                absensi.setId(rs.getInt("id"));
                absensi.setPesertaId(rs.getInt("peserta_id"));
                absensi.setProgramId(rs.getInt("program_id"));
                absensi.setTanggal(rs.getDate("tanggal"));
                absensi.setStatus(rs.getString("status"));
                absensi.setWaktuMasuk(rs.getTimestamp("waktu_masuk"));
                absensi.setWaktuKeluar(rs.getTimestamp("waktu_keluar"));
                absensi.setKeterangan(rs.getString("keterangan"));

                daftar.add(absensi);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return daftar;
    }

    // Menambahkan absensi

    public boolean save() {

        String sql = "INSERT INTO absensi "
                + "(peserta_id, program_id, tanggal, status, "
                + "waktu_masuk, waktu_keluar, keterangan) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        int hasil = DBHelper.insertQueryGetId(
            sql, pesertaId, programId, tanggal, status,
            waktuMasuk, waktuKeluar, keterangan
        );

        if (hasil > 0) {
            this.id = hasil;
            return true;
        }

        return false;
    }

    // Mengubah absensi

    public boolean update() {

        String sql = "UPDATE absensi SET "
                + "status = ?, waktu_masuk = ?, "
                + "waktu_keluar = ?, keterangan = ? "
                + "WHERE id = ?";

        return DBHelper.executeQuery(
            sql, status, waktuMasuk, waktuKeluar,
            keterangan, id
        );
    }

    // Menghapus absensi

    public boolean delete() {

        String sql = "DELETE FROM absensi WHERE id = ?";

        return DBHelper.executeQuery(sql, id);
    }
}
