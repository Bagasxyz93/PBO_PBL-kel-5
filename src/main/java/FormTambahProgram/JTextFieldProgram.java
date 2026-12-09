// Membuat input Nama dan Deskripsi
package src.main.java.FormTambahProgram;

import javax.swing.JTextField;

public class JTextFieldProgram { // untuk menerima input dari pengguna
    public JTextField txtNamaProgram;   // menyimpan input nama program
    public JTextField txtDeskripsi;     // menyimpan input deskripsi

    public JTextFieldProgram(JFrameProgram frame) {
        // TextField
        txtNamaProgram = new JTextField();
        txtDeskripsi = new JTextField();

        txtNamaProgram.setBounds(165, 45, 480, 28); // x, y, z, h
        txtDeskripsi.setBounds(165, 85, 480, 28);   // jarak komponen dari sisi kiri, jarak komponen dari sisi atas, lebar komponen, tinggi komponen

        frame.add(txtNamaProgram);
        frame.add(txtDeskripsi);
    }
}
