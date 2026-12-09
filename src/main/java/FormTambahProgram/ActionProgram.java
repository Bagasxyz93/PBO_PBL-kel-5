// Mengatur fungsi CRUD menggunakan ActionListener
package src.main.java.FormTambahProgram;

import javax.swing.JOptionPane;

public class ActionProgram {
    private int selectedRow = -1; // menyimpan nomor baris yang sedang dipilih

    public ActionProgram(JFrameProgram frame, JTextFieldProgram input, JButtonProgram button, JTableProgram table) {
        // ActionListener Create
        button.btnCreate.addActionListener(e -> {   // Menjalankan perintah ketika tombol diklik
            String namaProgram = input.txtNamaProgram.getText().trim();
            String deskripsi = input.txtDeskripsi.getText().trim();
            if (namaProgram.isEmpty() || deskripsi.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Nama Program dan Deskripsi Program harus diisi");
                return;
            }

            table.model.addRow(new Object[] {
                namaProgram, deskripsi
            });

            input.txtNamaProgram.setText("");
            input.txtDeskripsi.setText("");
        });

        // ActionListener Edit
        button.btnEdit.addActionListener(e -> {
            int row = table.tabel.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(frame, "Pilih program yang ingin diedit!");
                return;
            }

            selectedRow = row;

            input.txtNamaProgram.setText(
                table.model.getValueAt(row, 0).toString()
            );

            input.txtDeskripsi.setText(
                table.model.getValueAt(row, 1).toString()
            );

            button.btnCreate.setEnabled(false);
            button.btnUpdate.setEnabled(true);
            button.btnDelete.setEnabled(true);
        });

        // ActionListener Update
        button.btnUpdate.addActionListener(e -> {
            String namaProgram = input.txtNamaProgram.getText().trim();
            String deskripsi = input.txtDeskripsi.getText().trim();
            if (namaProgram.isEmpty() || deskripsi.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Nama Program dan Deskripsi Program harus diisi!");
                return;
            }

            if (selectedRow != -1) {
                table.model.setValueAt(namaProgram, selectedRow, 0);
                table.model.setValueAt(deskripsi, selectedRow, 1);
                JOptionPane.showMessageDialog(frame, "Data program berhasil diupdate!");

                input.txtNamaProgram.setText("");
                input.txtDeskripsi.setText("");

                selectedRow = -1;

                button.btnCreate.setEnabled(true);
                button.btnUpdate.setEnabled(false);
                button.btnDelete.setEnabled(false);

                table.tabel.clearSelection();
            }
        });

        // ActionListener Delete
        button.btnDelete.addActionListener(e -> {
            if (selectedRow != -1) {
                int konfirmasi = JOptionPane.showConfirmDialog(frame, "Yakin ingin menghapus program ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);

                if (konfirmasi == JOptionPane.YES_OPTION) {
                    table.model.removeRow(selectedRow);

                    input.txtNamaProgram.setText("");
                    input.txtDeskripsi.setText("");

                    selectedRow = -1;

                    button.btnCreate.setEnabled(true);
                    button.btnUpdate.setEnabled(false);
                    button.btnDelete.setEnabled(false);

                    table.tabel.clearSelection();
                }
            }
        });

        // ActionListener View
        button.btnView.addActionListener(e -> {
            int row = table.tabel.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(frame, "Pilih program terlebih dahulu!");
                return;
            }

            String namaProgram = table.model.getValueAt(row, 0).toString();
            String deskripsi = table.model.getValueAt(row, 1).toString();

            JOptionPane.showMessageDialog(frame, "Nama Program : " + namaProgram + "\nDeskripsi Program : " + deskripsi, "Detail Program Inkubasi", JOptionPane.INFORMATION_MESSAGE);
        });
    }
}
