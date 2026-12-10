
package Backend;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PengajuanIzin {

    private int id;
    private int absensiId;
    private String alasan;
    private String buktiFile;
    private String status;
    private String catatanMentor;
    private Integer disetujuiOleh;
    private java.sql.Date tanggalIzin;
    private java.sql.Timestamp waktuPengajuan;
    private java.sql.Timestamp waktuPersetujuan;

    public PengajuanIzin() {
    }

    public PengajuanIzin(int id, int absensiId, String alasan,
            String buktiFile, String status) {
        this.id = id;
        this.absensiId = absensiId;
        this.alasan = alasan;
        this.buktiFile = buktiFile;
        this.status = status;
    }

    // Getter dan Setter

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAbsensiId() {
        return absensiId;
    }

    public void setAbsensiId(int absensiId) {
        this.absensiId = absensiId;
    }

    public String getAlasan() {
        return alasan;
    }

    public void setAlasan(String alasan) {
        this.alasan = alasan;
    }

    public String getBuktiFile() {
        return buktiFile;
    }

    public void setBuktiFile(String buktiFile) {
        this.buktiFile = buktiFile;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCatatanMentor() {
        return catatanMentor;
    }

    public void setCatatanMentor(String catatanMentor) {
        this.catatanMentor = catatanMentor;
    }

    public Integer getDisetujuiOleh() {
        return disetujuiOleh;
    }

    public void setDisetujuiOleh(Integer disetujuiOleh) {
        this.disetujuiOleh = disetujuiOleh;
    }

    public java.sql.Date getTanggalIzin() {
        return tanggalIzin;
    }

    public void setTanggalIzin(java.sql.Date tanggalIzin) {
        this.tanggalIzin = tanggalIzin;
    }

    public java.sql.Timestamp getWaktuPengajuan() {
        return waktuPengajuan;
    }

    public void setWaktuPengajuan(java.sql.Timestamp waktuPengajuan) {
        this.waktuPengajuan = waktuPengajuan;
    }

    public java.sql.Timestamp getWaktuPersetujuan() {
        return waktuPersetujuan;
    }

    public void setWaktuPersetujuan(java.sql.Timestamp waktuPersetujuan) {
        this.waktuPersetujuan = waktuPersetujuan;
    }

    // Mengambil semua data pengajuan izin

    public static ArrayList<PengajuanIzin> getAll() {

        ArrayList<PengajuanIzin> daftar = new ArrayList<>();

        String sql = "SELECT * FROM pengajuan_izin ORDER BY id";

        try (Connection conn = DBHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                PengajuanIzin izin = new PengajuanIzin();

                izin.setId(rs.getInt("id"));
                izin.setAbsensiId(rs.getInt("absensi_id"));
                izin.setAlasan(rs.getString("alasan"));
                izin.setBuktiFile(rs.getString("bukti_file"));
                izin.setStatus(rs.getString("status"));
                izin.setCatatanMentor(rs.getString("catatan_mentor"));

                int idMentor = rs.getInt("disetujui_oleh");
                izin.setDisetujuiOleh(
                    rs.wasNull() ? null : idMentor
                );

                izin.setTanggalIzin(rs.getDate("tanggal_izin"));
                izin.setWaktuPengajuan(rs.getTimestamp("waktu_pengajuan"));
                izin.setWaktuPersetujuan(rs.getTimestamp("waktu_persetujuan"));

                daftar.add(izin);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return daftar;
    }

    // Menambahkan pengajuan izin

    public boolean save() {

        String sql = "INSERT INTO pengajuan_izin "
                + "(absensi_id, alasan, bukti_file, tanggal_izin) "
                + "VALUES (?, ?, ?, ?)";

        int hasil = DBHelper.insertQueryGetId(
            sql, absensiId, alasan, buktiFile, tanggalIzin
        );

        if (hasil > 0) {
            this.id = hasil;
            return true;
        }

        return false;
    }

    // Mengubah pengajuan izin

    public boolean update() {

        String sql = "UPDATE pengajuan_izin SET "
                + "alasan = ?, bukti_file = ?, tanggal_izin = ? "
                + "WHERE id = ?";

        return DBHelper.executeQuery(
            sql, alasan, buktiFile, tanggalIzin, id
        );
    }

    // Menghapus pengajuan izin

    public boolean delete() {

        String sql = "DELETE FROM pengajuan_izin WHERE id = ?";

        return DBHelper.executeQuery(sql, id);
    }

    // Mengubah status pengajuan oleh mentor

    public boolean updateStatus() {

        String sql = "UPDATE pengajuan_izin SET "
                + "status = ?, catatan_mentor = ?, "
                + "disetujui_oleh = ?, "
                + "waktu_persetujuan = CURRENT_TIMESTAMP "
                + "WHERE id = ?";

        return DBHelper.executeQuery(
            sql, status, catatanMentor, disetujuiOleh, id
        );
    }
}
