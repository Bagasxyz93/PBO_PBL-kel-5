//untuk menjalankan aplikasi (main)
package FormTambahProgram;

public class TambahProgram {
    public static void tampilForm(String nama) {
        // Membuat JFrame
        JFrameProgram frame = new JFrameProgram();
        
        // Membuat Label
        JLabelProgram label = new JLabelProgram(frame);

        // Membuat TextField
        JTextFieldProgram input = new JTextFieldProgram(frame);

        // Membuat Button
        JButtonProgram button = new JButtonProgram(frame);

        // Membuat JTable
        JTableProgram table = new JTableProgram(frame);

        // Membuat ActionListener
        ActionProgram action = new ActionProgram(frame, input, button, table, nama);

        // Menampilkan JFrame
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        tampilForm("Admin");
    }
}
