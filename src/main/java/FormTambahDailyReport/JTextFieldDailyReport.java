package src.main.java.FormTambahDailyReport;

import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JComboBox;

public class JTextFieldDailyReport {

    public JComboBox<String> cmbTanggal;
    public JComboBox<String> cmbBulan;
    public JComboBox<String> cmbTahun;

    public JTextField txtKegiatan;
    public JTextField txtBukti;

    public JTextFieldDailyReport(JFrame frame) {

        String[] tanggal = new String[32];
        tanggal[0] = "Tanggal";

        for (int i = 1; i <= 31; i++) {
            tanggal[i] = String.valueOf(i);
        }

        String[] bulan = {
            "Bulan", "Januari", "Februari", "Maret",
            "April", "Mei", "Juni", "Juli",
            "Agustus", "September", "Oktober",
            "November", "Desember"
        };

        String[] tahun = new String[12];
        tahun[0] = "Tahun";

        for (int i = 1; i < 12; i++) {
            tahun[i] = String.valueOf(2025 + i);
        }

        cmbTanggal = new JComboBox<>(tanggal);
        cmbBulan = new JComboBox<>(bulan);
        cmbTahun = new JComboBox<>(tahun);

        cmbTanggal.setBounds(230, 60, 100, 28);
        cmbBulan.setBounds(340, 60, 180, 28);
        cmbTahun.setBounds(530, 60, 100, 28);

        txtKegiatan = new JTextField();
        txtBukti = new JTextField();

        txtKegiatan.setBounds(230, 150, 700, 28);
        txtBukti.setBounds(230, 315, 570, 28);

        txtBukti.setEditable(false);

        frame.add(cmbTanggal);
        frame.add(cmbBulan);
        frame.add(cmbTahun);
        frame.add(txtKegiatan);
        frame.add(txtBukti);

    }
}