package FormTambahDailyReport;

public class TambahDailyReport {

    public static void tampilForm() {

        JFrameDailyReport frame = new JFrameDailyReport();

        JLabelDailyReport label = new JLabelDailyReport(frame);

        JTextFieldDailyReport input = new JTextFieldDailyReport(frame);

        JComboBoxDailyReport combo = new JComboBoxDailyReport(frame);

        JTextAreaDailyReport area = new JTextAreaDailyReport(frame);

        JButtonDailyReport button = new JButtonDailyReport(frame);

        JTableDailyReport table = new JTableDailyReport(frame);

        ActionDailyReport action = new ActionDailyReport(
            frame,
            input,
            combo,
            area,
            button,
            table
        );

        frame.setVisible(true);

    }

    public static void main(String[] args) {
        tampilForm();
    }
}