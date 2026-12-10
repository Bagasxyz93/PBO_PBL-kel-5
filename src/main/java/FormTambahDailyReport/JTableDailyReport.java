
package FormTambahDailyReport;

import javax.swing.JFrame;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;

public class JTableDailyReport {

    public DefaultTableModel model;
    public JTable tabel;

    public JTableDailyReport(JFrame frame) {

        String[] kolom = {
            "ID",
            "Tanggal",
            "Materi",
            "Kegiatan Utama",
            "Hasil",
            "Bukti Pekerjaan"
        };

        model = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabel = new JTable(model);

        // Menyembunyikan kolom ID
        tabel.getColumnModel().getColumn(0).setMinWidth(0);
        tabel.getColumnModel().getColumn(0).setMaxWidth(0);
        tabel.getColumnModel().getColumn(0).setWidth(0);

        JScrollPane scrollPane = new JScrollPane(tabel);
        scrollPane.setBounds(35, 420, 895, 350);

        frame.add(scrollPane);
    }
}
