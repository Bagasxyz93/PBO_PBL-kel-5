package Backend;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class Materi {

    private int id;
    private int mentorId;
    private int programId;
    private String judul;
    private String kontenMateri;
    private String fileMateri;
    private java.sql.Date tanggalPublikasi;

    public Materi() {
    }

    public Materi(int id, String judul) {
        this.id = id;
        this.judul = judul;
    }

    // Getter dan Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getMentorId() { return mentorId; }
    public void setMentorId(int mentorId) { this.mentorId = mentorId; }

    public int getProgramId() { return programId; }
    public void setProgramId(int programId) { this.programId = programId; }

    public String getJudul() { return judul; }
    public void setJudul(String judul) { this.judul = judul; }

    public String getKontenMateri() { return kontenMateri; }
    public void setKontenMateri(String kontenMateri) { this.kontenMateri = kontenMateri; }

    public String getFileMateri() { return fileMateri; }
    public void setFileMateri(String fileMateri) { this.fileMateri = fileMateri; }

    public java.sql.Date getTanggalPublikasi() { return tanggalPublikasi; }
    public void setTanggalPublikasi(java.sql.Date tanggalPublikasi) { this.tanggalPublikasi = tanggalPublikasi; }

    // Mengambil semua data materi secara lengkap
    public static ArrayList<Materi> getAll() {
        ArrayList<Materi> daftar = new ArrayList<>();
        String sql = "SELECT id, mentor_id, program_id, judul, konten_materi, file_materi, tanggal_publikasi "
                   + "FROM materi ORDER BY id";

        try (Connection conn = DBHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Materi m = new Materi();
                m.setId(rs.getInt("id"));
                m.setMentorId(rs.getInt("mentor_id"));
                m.setProgramId(rs.getInt("program_id"));
                m.setJudul(rs.getString("judul"));
                m.setKontenMateri(rs.getString("konten_materi"));
                m.setFileMateri(rs.getString("file_materi"));
                m.setTanggalPublikasi(rs.getDate("tanggal_publikasi"));
                daftar.add(m);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return daftar;
    }

    // Menambahkan materi
    public boolean save() {
        String sql = "INSERT INTO materi "
                + "(mentor_id, program_id, judul, konten_materi, "
                + "file_materi, tanggal_publikasi) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        int hasil = DBHelper.insertQueryGetId(
            sql, mentorId, programId, judul,
            kontenMateri, fileMateri, tanggalPublikasi
        );

        if (hasil > 0) {
            this.id = hasil;
            return true;
        }

        return false;
    }

    // Mengubah materi
    public boolean update() {
        String sql = "UPDATE materi SET "
                + "program_id = ?, judul = ?, konten_materi = ?, "
                + "file_materi = ?, tanggal_publikasi = ? "
                + "WHERE id = ?";

        return DBHelper.executeQuery(
            sql, programId, judul, kontenMateri,
            fileMateri, tanggalPublikasi, id
        );
    }

    // Menghapus materi
    public boolean delete() {
        String sql = "DELETE FROM materi WHERE id = ?";
        return DBHelper.executeQuery(sql, id);
    }

    @Override
    public String toString() {
        return judul;
    }
}