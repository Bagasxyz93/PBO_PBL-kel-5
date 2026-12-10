// mengatur tombol
package FormTambahDailyReport;

import javax.swing.JFrame;
import javax.swing.JButton;

public class JButtonDailyReport {
    public JButton btnUpload;
    public JButton btnCreate;
    public JButton btnUpdate;
    public JButton btnDelete;
    public JButton btnEdit;
    public JButton btnView;
    public JButton btnReset;
    public JButton btnKembali;

    public JButtonDailyReport(JFrame frame) {
        btnUpload = new JButton("Pilih File");
        btnCreate = new JButton("Create");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnEdit = new JButton("Edit");
        btnView = new JButton("View");
        btnReset = new JButton("Reset");
        btnKembali = new JButton("Kembali ke Dashboard");

        btnUpload.setBounds(810, 315, 120, 28);

        btnCreate.setBounds(35, 365, 120, 35);
        btnUpdate.setBounds(170, 365, 120, 35);
        btnDelete.setBounds(305, 365, 120, 35);
        btnEdit.setBounds(440, 365, 120, 35);
        btnView.setBounds(575, 365, 120, 35);
        btnReset.setBounds(710, 365, 120, 35);
        btnKembali.setBounds(750, 20, 230, 35);

        btnUpdate.setEnabled(false);
        btnDelete.setEnabled(false);

        frame.add(btnUpload);
        frame.add(btnCreate);
        frame.add(btnUpdate);
        frame.add(btnDelete);
        frame.add(btnEdit);
        frame.add(btnView);
        frame.add(btnReset);
        frame.add(btnKembali);
    }
}
