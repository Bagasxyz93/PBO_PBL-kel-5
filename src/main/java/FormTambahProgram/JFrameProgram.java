// Mengatur ukuran, judul, dan jendela
package src.main.java.FormTambahProgram;

import javax.swing.JFrame;

public class JFrameProgram extends JFrame{
    public JFrameProgram() {
        setSize(700, 430);                              // Mengatur ukuran jendela
        setTitle("Tambah Program Inkubasi");            // mengatur judul aplikasi
        setLocationRelativeTo(null);                    // membuat jendela muncul di tengah layar
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // menutup jendela sekaligus menghentikan program
        setLayout(null);                                // memungkinkan kita mengatur posisi komponen menggunakan setBounds()
    }
}
