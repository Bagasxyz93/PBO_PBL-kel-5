// Membuat label Nama Program dan Deskripsi
package FormTambahProgram;

import javax.swing.JLabel;

public class JLabelProgram{ // menampilkan tulisan
    public JLabel lblNamaProgram;   // label nama program
    public JLabel lblDeskripsi;     // label Deskripsi program

    public JLabelProgram(JFrameProgram frame) {
        // Label
        lblNamaProgram = new JLabel("Nama Program");
        lblDeskripsi = new JLabel("Deskripsi Program");

        lblNamaProgram.setBounds(35, 65, 120, 25);
        lblDeskripsi.setBounds(35, 105, 120, 25);

        frame.add(lblNamaProgram);
        frame.add(lblDeskripsi);
    }
}
