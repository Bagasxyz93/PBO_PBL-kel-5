
package FormTambahDailyReport;

import javax.swing.JFrame;
import javax.swing.JComboBox;
import Backend.Materi;

public class JComboBoxDailyReport {

    public JComboBox<Materi> cmbMateri;

    public JComboBoxDailyReport(JFrame frame) {

        cmbMateri = new JComboBox<>();

        cmbMateri.addItem(new Materi(0, "--- Pilih Materi ---"));

        for (Materi materi : Materi.getAll()) {
            cmbMateri.addItem(materi);
        }

        cmbMateri.setBounds(230, 105, 700, 28);

        frame.add(cmbMateri);
    }
}