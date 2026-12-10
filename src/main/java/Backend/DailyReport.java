
package Backend;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DailyReport {

    // Atribut sesuai tabel daily_report
    private int id;
    private int pesertaId;
    private int materiId;
    private java.sql.Date tanggal;
    private String judul;
    private String isiLaporan;
    private String buktiFile;
    private String linkBukti;
    private String status;
    private String catatanMentor;
    private String namaMateri;

    // Constructor
    public DailyReport() {
    }

    public DailyReport(int id, int pesertaId, int materiId,
            java.sql.Date tanggal, String judul,
            String isiLaporan, String buktiFile,
            String linkBukti, String status,
            String catatanMentor) {

        this.id = id;
        this.pesertaId = pesertaId;
        this.materiId = materiId;
        this.tanggal = tanggal;
        this.judul = judul;
        this.isiLaporan = isiLaporan;
        this.buktiFile = buktiFile;
        this.linkBukti = linkBukti;
        this.status = status;
        this.catatanMentor = catatanMentor;
    }

    public String getNamaMateri() {
        return namaMateri;
    }

    public void setNamaMateri(String namaMateri) {
        this.namaMateri = namaMateri;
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

    public int getMateriId() {
        return materiId;
    }

    public void setMateriId(int materiId) {
        this.materiId = materiId;
    }

    public java.sql.Date getTanggal() {
        return tanggal;
    }

    public void setTanggal(java.sql.Date tanggal) {
        this.tanggal = tanggal;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getIsiLaporan() {
        return isiLaporan;
    }

    public void setIsiLaporan(String isiLaporan) {
        this.isiLaporan = isiLaporan;
    }

    public String getBuktiFile() {
        return buktiFile;
    }

    public void setBuktiFile(String buktiFile) {
        this.buktiFile = buktiFile;
    }

    public String getLinkBukti() {
        return linkBukti;
    }

    public void setLinkBukti(String linkBukti) {
        this.linkBukti = linkBukti;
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

    // Mengambil semua data daily_report
    public static ArrayList<DailyReport> getAll() {

        ArrayList<DailyReport> list = new ArrayList<>();

        String sql = "SELECT * FROM daily_report ORDER BY id";

        try (java.sql.Connection conn = DBHelper.getConnection();
             java.sql.PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                DailyReport dr = new DailyReport();

                dr.setId(rs.getInt("id"));
                dr.setPesertaId(rs.getInt("peserta_id"));
                dr.setMateriId(rs.getInt("materi_id"));
                dr.setTanggal(rs.getDate("tanggal"));
                dr.setJudul(rs.getString("judul"));
                dr.setIsiLaporan(rs.getString("isi_laporan"));
                dr.setBuktiFile(rs.getString("bukti_file"));
                dr.setLinkBukti(rs.getString("link_bukti"));
                dr.setStatus(rs.getString("status"));
                dr.setCatatanMentor(rs.getString("catatan_mentor"));

                list.add(dr);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // Mengambil laporan berdasarkan peserta yang login
    public static ArrayList<DailyReport> getByPeserta(int pesertaId) {
    
        ArrayList<DailyReport> list = new ArrayList<>();
    
        String sql = "SELECT d.*, m.judul AS nama_materi "
                + "FROM daily_report d "
                + "JOIN materi m ON d.materi_id = m.id "
                + "WHERE d.peserta_id = ? "
                + "ORDER BY d.tanggal DESC, d.id DESC";
    
        try (java.sql.Connection conn = DBHelper.getConnection();
             java.sql.PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, pesertaId);
            
            try (ResultSet rs = ps.executeQuery()) {
            
                while (rs.next()) {
                
                    DailyReport dr = new DailyReport();
                
                    dr.setId(rs.getInt("id"));
                    dr.setPesertaId(rs.getInt("peserta_id"));
                    dr.setMateriId(rs.getInt("materi_id"));
                    dr.setTanggal(rs.getDate("tanggal"));
                    dr.setJudul(rs.getString("judul"));
                    dr.setIsiLaporan(rs.getString("isi_laporan"));
                    dr.setBuktiFile(rs.getString("bukti_file"));
                    dr.setLinkBukti(rs.getString("link_bukti"));
                    dr.setStatus(rs.getString("status"));
                    dr.setCatatanMentor(rs.getString("catatan_mentor"));
                    dr.setNamaMateri(rs.getString("nama_materi"));
                
                    list.add(dr);
                }
            }
        
        } catch (SQLException e) {
            e.printStackTrace();
        }
    
        return list;
    }

    // Menyimpan data daily_report
    public boolean save() {

        String sql = "INSERT INTO daily_report "
                + "(peserta_id, materi_id, tanggal, judul, "
                + "isi_laporan, bukti_file, link_bukti) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        int hasil = DBHelper.insertQueryGetId(
                sql,
                pesertaId,
                materiId,
                tanggal,
                judul,
                isiLaporan,
                buktiFile,
                linkBukti
        );

        if (hasil > 0) {
            this.id = hasil;
            return true;
        }

        return false;
    }

    // Mengubah data daily_report
    public boolean update() {

        String sql = "UPDATE daily_report SET "
                + "materi_id = ?, tanggal = ?, judul = ?, "
                + "isi_laporan = ?, bukti_file = ?, link_bukti = ? "
                + "WHERE id = ?";

        return DBHelper.executeQuery(
                sql,
                materiId,
                tanggal,
                judul,
                isiLaporan,
                buktiFile,
                linkBukti,
                id
        );
    }

    // Menghapus data daily_report
    public boolean delete() {

        String sql = "DELETE FROM daily_report WHERE id = ?";

        return DBHelper.executeQuery(sql, id);
    }
}
