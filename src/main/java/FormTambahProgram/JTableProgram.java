// Membuat tabel dan kolom
package FormTambahProgram;

import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel; // mengatur data dan kolom tabel

public class JTableProgram {
    public DefaultTableModel model;
    public JTable tabel;

    public JTableProgram(JFrameProgram frame) {
        //Jtable
        String[] kolom = {"ID", "Nama Program", "Deskripsi Program"};

        model = new DefaultTableModel(kolom, 0) { // Membuat tabel kosong dengan dua kolom
            @Override 
            public boolean isCellEditable(int row, int column) { // membuat isi tabel tidak bisa diedit langsung
                return false;
            }
        };

        tabel = new JTable(model);

        // Menyembunyikan kolom ID
        tabel.getColumnModel().getColumn(0).setMinWidth(0);
        tabel.getColumnModel().getColumn(0).setMaxWidth(0);
        tabel.getColumnModel().getColumn(0).setWidth(0);

        JScrollPane scrollPane = new JScrollPane(tabel); // fitur scroll
        scrollPane.setBounds(35, 220, 460, 150);

        frame.add(scrollPane);
    }
}
