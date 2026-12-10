package FormTambahProgram;

import FormLogin.JframeAdmin;
import Backend.Program;
import javax.swing.JOptionPane;

public class ActionProgram {

    private int selectedRow = -1;
    private int selectedId = -1;
    private String nama;

    public ActionProgram(JFrameProgram frame, JTextFieldProgram input,
            JButtonProgram button, JTableProgram table, String namaAdmin) {

        this.nama = namaAdmin;

        // Mengambil data dari database
        tampilData(table);

        // KEMBALI KE DASHBOARD
        button.btnKembali.addActionListener(e -> {
            frame.dispose();
            JframeAdmin.tampilForm(nama);
        });

        // CREATE
        button.btnCreate.addActionListener(e -> {
            String nama = input.txtNamaProgram.getText().trim();
            String deskripsi = input.txtDeskripsi.getText().trim();

            if (nama.isEmpty() || deskripsi.isEmpty()) {
                JOptionPane.showMessageDialog(frame,
                        "Nama Program dan Deskripsi Program harus diisi!");
                return;
            }

            Program program = new Program();
            program.setNamaProgram(nama);
            program.setDeskripsi(deskripsi);

            if (program.save()) {
                JOptionPane.showMessageDialog(frame,
                        "Program berhasil ditambahkan!");
                tampilData(table);
                reset(input, button, table);
            } else {
                JOptionPane.showMessageDialog(frame,
                        "Gagal menambahkan program!");
            }
        });

        // EDIT
        button.btnEdit.addActionListener(e -> {
            int row = table.tabel.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(frame,
                        "Pilih program yang ingin diedit!");
                return;
            }

            selectedRow = row;
            selectedId = Integer.parseInt(
                    table.model.getValueAt(row, 0).toString());

            input.txtNamaProgram.setText(
                    table.model.getValueAt(row, 1).toString());

            input.txtDeskripsi.setText(
                    table.model.getValueAt(row, 2).toString());

            button.btnCreate.setEnabled(false);
            button.btnUpdate.setEnabled(true);
            button.btnDelete.setEnabled(true);
        });

        // UPDATE
        button.btnUpdate.addActionListener(e -> {
            String nama = input.txtNamaProgram.getText().trim();
            String deskripsi = input.txtDeskripsi.getText().trim();

            if (selectedId == -1) {
                return;
            }

            if (nama.isEmpty() || deskripsi.isEmpty()) {
                JOptionPane.showMessageDialog(frame,
                        "Nama Program dan Deskripsi Program harus diisi!");
                return;
            }

            Program program = new Program(
                    selectedId, nama, deskripsi);

            if (program.update()) {
                JOptionPane.showMessageDialog(frame,
                        "Data program berhasil diupdate!");
                tampilData(table);
                reset(input, button, table);
            } else {
                JOptionPane.showMessageDialog(frame,
                        "Gagal mengupdate program!");
            }
        });

        // DELETE
        button.btnDelete.addActionListener(e -> {
            if (selectedId == -1) {
                return;
            }

            int konfirmasi = JOptionPane.showConfirmDialog(
                    frame,
                    "Yakin ingin menghapus program ini?",
                    "Konfirmasi Hapus",
                    JOptionPane.YES_NO_OPTION);

            if (konfirmasi == JOptionPane.YES_OPTION) {
                Program program = new Program();
                program.setId(selectedId);

                if (program.delete()) {
                    JOptionPane.showMessageDialog(frame,
                            "Program berhasil dihapus!");
                    tampilData(table);
                    reset(input, button, table);
                } else {
                    JOptionPane.showMessageDialog(frame,
                            "Gagal menghapus program!");
                }
            }
        });

        // VIEW
        button.btnView.addActionListener(e -> {
            int row = table.tabel.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(frame,
                        "Pilih program terlebih dahulu!");
                return;
            }

            String nama = table.model.getValueAt(row, 1).toString();
            String deskripsi = table.model.getValueAt(row, 2).toString();

            JOptionPane.showMessageDialog(
                    frame,
                    "Nama Program : " + nama
                    + "\nDeskripsi Program : " + deskripsi,
                    "Detail Program Inkubasi",
                    JOptionPane.INFORMATION_MESSAGE);
        });
    }

    // Menampilkan data dari database ke tabel
    private void tampilData(JTableProgram table) {
        table.model.setRowCount(0);

        for (Program program : Program.getAll()) {
            table.model.addRow(new Object[]{
                program.getId(),
                program.getNamaProgram(),
                program.getDeskripsi()
            });
        }
    }

    // Mengosongkan form dan mengatur tombol
    private void reset(JTextFieldProgram input,
            JButtonProgram button, JTableProgram table) {

        input.txtNamaProgram.setText("");
        input.txtDeskripsi.setText("");

        selectedRow = -1;
        selectedId = -1;

        button.btnCreate.setEnabled(true);
        button.btnUpdate.setEnabled(false);
        button.btnDelete.setEnabled(false);

        table.tabel.clearSelection();
    }
}
