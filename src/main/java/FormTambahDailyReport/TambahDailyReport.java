package FormTambahDailyReport;

import javax.swing.JButton;

public class TambahDailyReport {

    public static void tampilForm(int pesertaId, String nisn, String nama, String program) {
        
        JFrameDailyReport frame = new JFrameDailyReport();
        
        JLabelDailyReport label = new JLabelDailyReport(frame);
        JTextFieldDailyReport input = new JTextFieldDailyReport(frame);
        JComboBoxDailyReport combo = new JComboBoxDailyReport(frame);
        JTextAreaDailyReport area = new JTextAreaDailyReport(frame);
        JTableDailyReport table = new JTableDailyReport(frame);
        JButtonDailyReport button = new JButtonDailyReport(frame);
        
        ActionDailyReport action = new ActionDailyReport(
            frame,
            input,
            combo,
            area,
            button,
            table,
            pesertaId,
            nisn,
            nama,
            program
        );
    
        frame.setVisible(true);
    }
}
