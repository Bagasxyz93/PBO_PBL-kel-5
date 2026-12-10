package FormTambahDailyReport;

import FormLogin.JframeSiswa;
import com.toedter.calendar.JDateChooser;
import Backend.DailyReport;
import Backend.Materi;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import java.text.SimpleDateFormat;
import java.sql.Date;
import java.util.ArrayList;

public class ActionDailyReport {

    private String fileBukti = "";
    private int selectedId = -1;
    private int pesertaId;
    private String nisn;
    private String nama;
    private String program;

    private SimpleDateFormat formatTanggal =
            new SimpleDateFormat("dd-MM-yyyy");

    public ActionDailyReport(
            JFrameDailyReport frame,
            JTextFieldDailyReport input,
            JComboBoxDailyReport combo,
            JTextAreaDailyReport area,
            JButtonDailyReport button,
            JTableDailyReport table,
            int pesertaId,
            String nisn,
            String nama,
            String program) {

        this.pesertaId = pesertaId;
        this.nisn = nisn;
        this.nama = nama;
        this.program = program;

        // KEMBALI KE DASHBOARD
        button.btnKembali.addActionListener(e -> {
            frame.dispose();
            JframeSiswa.tampilForm(pesertaId, nisn, nama, program);
        });

        // Menampilkan data dari database saat form dibuka
        tampilData(table);

        // UPLOAD FILE
        button.btnUpload.addActionListener(e -> {

            JFileChooser chooser = new JFileChooser();

            int hasil = chooser.showOpenDialog(frame);

            if (hasil == JFileChooser.APPROVE_OPTION) {

                fileBukti = chooser.getSelectedFile().getAbsolutePath();
                input.txtBukti.setText(fileBukti);
            }
        });

        // CREATE
        button.btnCreate.addActionListener(e -> {

            Materi materi = (Materi) combo.cmbMateri.getSelectedItem();

            String tanggal = ambilTanggal(input);
            String kegiatan = input.txtKegiatan.getText().trim();
            String hasil = area.txtHasil.getText().trim();

            if (tanggal.isEmpty()
                    || materi == null || materi.getId() == 0
                    || kegiatan.isEmpty()
                    || hasil.isEmpty()
                    || fileBukti.isEmpty()) {

                JOptionPane.showMessageDialog(frame,
                        "Semua data harus diisi!");
                return;
            }

            if (hasil.length() < 30) {

                JOptionPane.showMessageDialog(frame,
                        "Hasil laporan minimal 30 karakter!");
                return;
            }

            DailyReport laporan = new DailyReport();

            laporan.setPesertaId(pesertaId);
            laporan.setMateriId(materi.getId());
            laporan.setTanggal(Date.valueOf(
                    formatTanggal.format(input.dateChooser.getDate())
                            .substring(6, 10) + "-"
                    + formatTanggal.format(input.dateChooser.getDate())
                            .substring(3, 5) + "-"
                    + formatTanggal.format(input.dateChooser.getDate())
                            .substring(0, 2)
            ));
            laporan.setJudul(kegiatan);
            laporan.setIsiLaporan(hasil);
            laporan.setBuktiFile(fileBukti);
            laporan.setLinkBukti(null);

            if (laporan.save()) {

                JOptionPane.showMessageDialog(frame,
                        "Daily Report berhasil ditambahkan!");

                tampilData(table);
                resetForm(input, combo, area, button, table);

            } else {

                JOptionPane.showMessageDialog(frame,
                        "Gagal menambahkan laporan!\n"
                        + "Periksa data atau kemungkinan laporan tanggal dan materi tersebut sudah ada.");
            }
        });

        // EDIT
        button.btnEdit.addActionListener(e -> {

            int row = table.tabel.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(frame,
                        "Pilih laporan yang ingin diedit!");
                return;
            }

            selectedId = Integer.parseInt(
                    table.model.getValueAt(row, 0).toString());

            try {
                java.util.Date tanggal = formatTanggal.parse(
                        table.model.getValueAt(row, 1).toString());

                input.dateChooser.setDate(tanggal);

            } catch (java.text.ParseException ex) {
                JOptionPane.showMessageDialog(frame,
                        "Format tanggal tidak valid!");
                return;
            }

            int materiId = cariMateriId(
                    table.model.getValueAt(row, 2).toString(), combo);

            if (materiId == -1) {
                JOptionPane.showMessageDialog(frame,
                        "Materi tidak ditemukan!");
                return;
            }

            input.txtKegiatan.setText(
                    table.model.getValueAt(row, 3).toString());

            area.txtHasil.setText(
                    table.model.getValueAt(row, 4).toString());

            fileBukti = table.model.getValueAt(row, 5).toString();
            input.txtBukti.setText(fileBukti);

            button.btnCreate.setEnabled(false);
            button.btnUpdate.setEnabled(true);
            button.btnDelete.setEnabled(true);
        });

        // UPDATE
        button.btnUpdate.addActionListener(e -> {

            Materi materi = (Materi) combo.cmbMateri.getSelectedItem();

            String tanggal = ambilTanggal(input);
            String kegiatan = input.txtKegiatan.getText().trim();
            String hasil = area.txtHasil.getText().trim();

            if (selectedId == -1) {
                return;
            }

            if (tanggal.isEmpty()
                    || materi == null
                    || kegiatan.isEmpty()
                    || hasil.isEmpty()
                    || fileBukti.isEmpty()) {

                JOptionPane.showMessageDialog(frame,
                        "Semua data harus diisi!");
                return;
            }

            if (hasil.length() < 30) {

                JOptionPane.showMessageDialog(frame,
                        "Hasil laporan minimal 30 karakter!");
                return;
            }

            DailyReport laporan = new DailyReport();

            laporan.setId(selectedId);
            laporan.setMateriId(materi.getId());

            String tanggalDatabase =
                    tanggal.substring(6, 10) + "-"
                    + tanggal.substring(3, 5) + "-"
                    + tanggal.substring(0, 2);

            laporan.setTanggal(Date.valueOf(tanggalDatabase));
            laporan.setJudul(kegiatan);
            laporan.setIsiLaporan(hasil);
            laporan.setBuktiFile(fileBukti);
            laporan.setLinkBukti(null);

            if (laporan.update()) {

                JOptionPane.showMessageDialog(frame,
                        "Daily Report berhasil diupdate!");

                tampilData(table);
                resetForm(input, combo, area, button, table);

            } else {

                JOptionPane.showMessageDialog(frame,
                        "Gagal mengupdate Daily Report!");
            }
        });

        // DELETE
        button.btnDelete.addActionListener(e -> {

            if (selectedId == -1) {
                return;
            }

            int konfirmasi = JOptionPane.showConfirmDialog(
                    frame,
                    "Yakin ingin menghapus laporan ini?",
                    "Konfirmasi Hapus",
                    JOptionPane.YES_NO_OPTION
            );

            if (konfirmasi == JOptionPane.YES_OPTION) {

                DailyReport laporan = new DailyReport();
                laporan.setId(selectedId);

                if (laporan.delete()) {

                    JOptionPane.showMessageDialog(frame,
                            "Daily Report berhasil dihapus!");

                    tampilData(table);
                    resetForm(input, combo, area, button, table);

                } else {

                    JOptionPane.showMessageDialog(frame,
                            "Gagal menghapus Daily Report!");
                }
            }
        });

        // VIEW
        button.btnView.addActionListener(e -> {

            int row = table.tabel.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(frame,
                        "Pilih laporan terlebih dahulu!");
                return;
            }

            String detail =
                    "Tanggal: " + table.model.getValueAt(row, 1)
                    + "\nMateri: " + table.model.getValueAt(row, 2)
                    + "\nKegiatan: " + table.model.getValueAt(row, 3)
                    + "\nHasil: " + table.model.getValueAt(row, 4)
                    + "\nBukti: " + table.model.getValueAt(row, 5);

            JOptionPane.showMessageDialog(
                    frame,
                    detail,
                    "Detail Daily Report",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });

        // RESET
        button.btnReset.addActionListener(e -> {
            resetForm(input, combo, area, button, table);
        });
    }

    // Mengambil tanggal dari kalender
    private String ambilTanggal(JTextFieldDailyReport input) {

        java.util.Date tanggal = input.dateChooser.getDate();

        if (tanggal == null) {
            return "";
        }

        return formatTanggal.format(tanggal);
    }

    // Mengambil ID materi berdasarkan nama
    private int cariMateriId(
            String namaMateri,
            JComboBoxDailyReport combo) {

        for (int i = 0; i < combo.cmbMateri.getItemCount(); i++) {

            Materi materi = combo.cmbMateri.getItemAt(i);

            if (materi != null
                    && materi.getJudul().equals(namaMateri)) {

                combo.cmbMateri.setSelectedIndex(i);
                return materi.getId();
            }
        }

        return -1;
    }

    // Menampilkan data dari database
    private void tampilData(JTableDailyReport table) {

        table.model.setRowCount(0);

        ArrayList<DailyReport> daftar =
                DailyReport.getByPeserta(pesertaId);

        for (DailyReport laporan : daftar) {

            table.model.addRow(new Object[]{
                laporan.getId(),
                formatTanggal.format(laporan.getTanggal()),
                laporan.getNamaMateri(),
                laporan.getJudul(),
                laporan.getIsiLaporan(),
                laporan.getBuktiFile()
            });
        }
    }

    // Reset form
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
        selectedId = -1;

        button.btnCreate.setEnabled(true);
        button.btnUpdate.setEnabled(false);
        button.btnDelete.setEnabled(false);

        table.tabel.clearSelection();
    }
}
