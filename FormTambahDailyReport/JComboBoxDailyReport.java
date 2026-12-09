// pilihan materi
package FormTambahDailyReport;

import javax.swing.JFrame;
import javax.swing.JComboBox;

public class JComboBoxDailyReport {
    public JComboBox<String> cmbMateri;

    public JComboBoxDailyReport(JFrame frame) {
        String[] daftarMateri = {
            "--- Pilih Materi ---",
            "Materi 1",
            "Materi 2",
            "Materi 3"
        };

        cmbMateri = new JComboBox<>(daftarMateri);
        cmbMateri.setBounds(230, 105, 700, 28);

        frame.add(cmbMateri);
    }
}
