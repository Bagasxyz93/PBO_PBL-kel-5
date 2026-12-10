// Membuat tombol Create, Update, Delete, Edit, View
package FormTambahProgram;

import javax.swing.JButton;

public class JButtonProgram {
    public JButton btnCreate;
    public JButton btnUpdate;
    public JButton btnDelete;
    public JButton btnEdit;
    public JButton btnView;
    public JButton btnKembali;    

    public JButtonProgram(JFrameProgram frame) {
        // Button
        btnCreate = new JButton("Create");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnEdit = new JButton("Edit");
        btnView = new JButton("View");
        btnKembali = new JButton("Kembali ke Dashboard");

        btnCreate.setBounds(35, 145, 130, 35);
        btnUpdate.setBounds(180, 145, 130, 35);
        btnDelete.setBounds(325, 145, 130, 35);
        btnEdit.setBounds(525, 240, 120, 35);
        btnView.setBounds(525, 290, 120, 35);
        btnKembali.setBounds(465, 20, 200, 35);

        btnUpdate.setEnabled(false); // Membuat tombol Update dan Delete tidak bisa digunakan sebelum memilih data untuk diedit
        btnDelete.setEnabled(false);

        frame.add(btnCreate);
        frame.add(btnUpdate);
        frame.add(btnDelete);
        frame.add(btnEdit);
        frame.add(btnView);
        frame.add(btnKembali);
    }
}
