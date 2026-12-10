
package FormTambahDailyReport;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.Date;

public class ActionDailyReport {

    private String fileBukti = "";
    private int selectedRow = -1;

    private SimpleDateFormat formatTanggal =
            new SimpleDateFormat("dd-MM-yyyy");

    // Mengambil tanggal dari kalender
    private String ambilTanggal(JTextFieldDailyReport input) {

        Date tanggal = input.dateChooser.getDate();

        if (tanggal == null) {
            return "";
        }

        return formatTanggal.format(tanggal);
    }

    public ActionDailyReport(
            JFrameDailyReport frame,
            JTextFieldDailyReport input,
            JComboBoxDailyReport combo,
            JTextAreaDailyReport area,
            JButtonDailyReport button,
            JTableDailyReport table) {

        // Upload file
        button.btnUpload.addActionListener(e -> {

            JFileChooser chooser = new JFileChooser();

            int hasil = chooser.showOpenDialog(frame);

            if (hasil == JFileChooser.APPROVE_OPTION) {

                fileBukti = chooser.getSelectedFile().getAbsolutePath();
                input.txtBukti.setText(fileBukti);

            }
        });

        // Create
        button.btnCreate.addActionListener(e -> {

            String tanggal = ambilTanggal(input);
            String materi = combo.cmbMateri.getSelectedItem().toString();
            String kegiatan = input.txtKegiatan.getText().trim();
            String hasil = area.txtHasil.getText().trim();

            if (tanggal.isEmpty()
                    || materi.equals("--- Pilih Materi ---")
                    || kegiatan.isEmpty()
                    || hasil.isEmpty()
                    || fileBukti.isEmpty()) {

                JOptionPane.showMessageDialog(frame, "Semua data harus diisi!");
                return;
            }

            if (hasil.length() < 30) {

                JOptionPane.showMessageDialog(
                    frame, "Hasil laporan minimal 30 karakter!"
                );
                return;
            }

            table.model.addRow(new Object[]{
                tanggal, materi, kegiatan, hasil, fileBukti
            });

            JOptionPane.showMessageDialog(
                frame, "Daily Report berhasil ditambahkan!"
            );

            resetForm(input, combo, area, button, table);
        });

        // Edit
        button.btnEdit.addActionListener(e -> {

            int row = table.tabel.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(
                    frame, "Pilih laporan yang ingin diedit!"
                );
                return;
            }

            selectedRow = row;

            try {
                Date tanggal = formatTanggal.parse(
                    table.model.getValueAt(row, 0).toString()
                );

                input.dateChooser.setDate(tanggal);

            } catch (ParseException ex) {
                JOptionPane.showMessageDialog(
                    frame, "Format tanggal tidak valid!"
                );
                return;
            }

            combo.cmbMateri.setSelectedItem(
                table.model.getValueAt(row, 1).toString()
            );

            input.txtKegiatan.setText(
                table.model.getValueAt(row, 2).toString()
            );

            area.txtHasil.setText(
                table.model.getValueAt(row, 3).toString()
            );

            fileBukti = table.model.getValueAt(row, 4).toString();
            input.txtBukti.setText(fileBukti);

            button.btnCreate.setEnabled(false);
            button.btnUpdate.setEnabled(true);
            button.btnDelete.setEnabled(true);
        });

        // Update
        button.btnUpdate.addActionListener(e -> {

            String tanggal = ambilTanggal(input);
            String materi = combo.cmbMateri.getSelectedItem().toString();
            String kegiatan = input.txtKegiatan.getText().trim();
            String hasil = area.txtHasil.getText().trim();

            if (tanggal.isEmpty()
                    || materi.equals("--- Pilih Materi ---")
                    || kegiatan.isEmpty()
                    || hasil.isEmpty()
                    || fileBukti.isEmpty()) {

                JOptionPane.showMessageDialog(
                    frame, "Semua data harus diisi!"
                );
                return;
            }

            if (hasil.length() < 30) {

                JOptionPane.showMessageDialog(
                    frame, "Hasil laporan minimal 30 karakter!"
                );
                return;
            }

            if (selectedRow != -1) {

                table.model.setValueAt(tanggal, selectedRow, 0);
                table.model.setValueAt(materi, selectedRow, 1);
                table.model.setValueAt(kegiatan, selectedRow, 2);
                table.model.setValueAt(hasil, selectedRow, 3);
                table.model.setValueAt(fileBukti, selectedRow, 4);

                JOptionPane.showMessageDialog(
                    frame, "Daily Report berhasil diupdate!"
                );

                resetForm(input, combo, area, button, table);
            }
        });

        // Delete
        button.btnDelete.addActionListener(e -> {

            if (selectedRow != -1) {

                int konfirmasi = JOptionPane.showConfirmDialog(
                    frame,
                    "Yakin ingin menghapus laporan ini?",
                    "Konfirmasi Hapus",
                    JOptionPane.YES_NO_OPTION
                );

                if (konfirmasi == JOptionPane.YES_OPTION) {

                    table.model.removeRow(selectedRow);

                    resetForm(input, combo, area, button, table);
                }
            }
        });

        // View
        button.btnView.addActionListener(e -> {

            int row = table.tabel.getSelectedRow();

            if (row == -1) {

                JOptionPane.showMessageDialog(
                    frame, "Pilih laporan terlebih dahulu!"
                );
                return;
            }

            String detail =
                    "Tanggal: " + table.model.getValueAt(row, 0)
                    + "\nMateri: " + table.model.getValueAt(row, 1)
                    + "\nKegiatan: " + table.model.getValueAt(row, 2)
                    + "\nHasil: " + table.model.getValueAt(row, 3)
                    + "\nBukti: " + table.model.getValueAt(row, 4);

            JOptionPane.showMessageDialog(
                frame,
                detail,
                "Detail Daily Report",
                JOptionPane.INFORMATION_MESSAGE
            );
        });

        // Reset
        button.btnReset.addActionListener(e -> {

            resetForm(input, combo, area, button, table);

        });
    }

    // Method Reset Form
    private void resetForm(
            JTextFieldDailyReport input,
            JComboBoxDailyReport combo,
            JTextAreaDailyReport area,
            JButtonDailyReport button,
            JTableDailyReport table) {

        input.dateChooser.setDate(null);

        combo.cmbMateri.setSelectedIndex(0);

        input.txtKegiatan.setText("");
        area.txtHasil.setText("");
        input.txtBukti.setText("");

        fileBukti = "";
        selectedRow = -1;

        button.btnCreate.setEnabled(true);
        button.btnUpdate.setEnabled(false);
        button.btnDelete.setEnabled(false);

        table.tabel.clearSelection();
    }
}
