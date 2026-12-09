// input hasil laporan
package src.main.java.FormTambahDailyReport;

import javax.swing.JFrame;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;

public class JTextAreaDailyReport {
    public JTextArea txtHasil;

    public JTextAreaDailyReport(JFrame frame) {
        txtHasil = new JTextArea();

        txtHasil.setLineWrap(true);
        txtHasil.setWrapStyleWord(true);

        JScrollPane scrollHasil = new JScrollPane(txtHasil);
        scrollHasil.setBounds(230, 195, 700, 100);

        frame.add(scrollHasil);
    }
}
