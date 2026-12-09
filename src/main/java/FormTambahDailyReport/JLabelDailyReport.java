// mengatur semua label
package src.main.java.FormTambahDailyReport;

import javax.swing.JFrame;
import javax.swing.JLabel;

public class JLabelDailyReport {
    public JLabel lblJudul;
    public JLabel lblTanggal;
    public JLabel lblMateri;
    public JLabel lblKegiatan;
    public JLabel lblHasil;
    public JLabel lblBukti;

    public JLabelDailyReport(JFrame frame) {
        lblJudul = new JLabel("DAILY REPORT");
        lblTanggal = new JLabel("Tanggal Pelaksanaan");
        lblMateri = new JLabel("Materi Pembelajaran");
        lblKegiatan = new JLabel("Kegiatan Utama");
        lblHasil = new JLabel("Yang Didapatkan / Hasil");
        lblBukti = new JLabel("Upload Dokumen / Bukti Pengerjaan");

        lblJudul.setBounds(35, 15, 300, 30);
        lblTanggal.setBounds(35, 60, 180, 25);
        lblMateri.setBounds(35, 105, 180, 25);
        lblKegiatan.setBounds(35, 150, 180, 25);
        lblHasil.setBounds(35, 195, 180, 25);
        lblBukti.setBounds(35, 315, 250, 25);

        frame.add(lblJudul);
        frame.add(lblTanggal);
        frame.add(lblMateri);
        frame.add(lblKegiatan);
        frame.add(lblHasil);
        frame.add(lblBukti);
    }
}
