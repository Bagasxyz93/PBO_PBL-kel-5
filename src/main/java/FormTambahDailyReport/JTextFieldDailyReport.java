
package FormTambahDailyReport;

import javax.swing.JFrame;
import javax.swing.JTextField;
import com.toedter.calendar.JDateChooser;

public class JTextFieldDailyReport {

    public JDateChooser dateChooser;

    public JTextField txtKegiatan;
    public JTextField txtBukti;

    public JTextFieldDailyReport(JFrame frame) {

        // Kalender tanggal
        dateChooser = new JDateChooser();
        dateChooser.setDateFormatString("dd-MM-yyyy");
        dateChooser.setBounds(230, 60, 180, 28);

        // Text Field Kegiatan
        txtKegiatan = new JTextField();
        txtKegiatan.setBounds(230, 150, 700, 28);

        // Text Field Bukti
        txtBukti = new JTextField();
        txtBukti.setBounds(230, 315, 570, 28);
        txtBukti.setEditable(false);

        frame.add(dateChooser);
        frame.add(txtKegiatan);
        frame.add(txtBukti);
    }
}