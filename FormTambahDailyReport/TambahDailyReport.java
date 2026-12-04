
package FormTambahDailyReport;

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JComboBox;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.JOptionPane;
import javax.swing.JFileChooser;
import javax.swing.table.DefaultTableModel;

public class TambahDailyReport {

    public static void main(String[] args) {

        JFrame frame = new JFrame();

        frame.setSize(1000, 850);
        frame.setTitle("Tambah Daily Report");
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        // Label
        JLabel lblJudul = new JLabel("DAILY REPORT");
        JLabel lblTanggal = new JLabel("Tanggal Pelaksanaan");
        JLabel lblMateri = new JLabel("Materi Pembelajaran");
        JLabel lblKegiatan = new JLabel("Kegiatan Utama");
        JLabel lblHasil = new JLabel("Yang Didapatkan / Hasil");
        JLabel lblBukti = new JLabel("Upload Dokumen / Bukti Pekerjaan");

        lblJudul.setBounds(35, 15, 300, 30);
        lblTanggal.setBounds(35, 60, 180, 25);
        lblMateri.setBounds(35, 105, 180, 25);
        lblKegiatan.setBounds(35, 150, 180, 25);
        lblHasil.setBounds(35, 195, 180, 25);
        lblBukti.setBounds(35, 315, 250, 25);

        frame.add(lblJudul);
        frame.add(lblTanggal);
        frame.add(lblMateri);
        frame.add(lblKegiatan);
        frame.add(lblHasil);
        frame.add(lblBukti);

        // TextField
        JTextField txtTanggal = new JTextField();
        JTextField txtKegiatan = new JTextField();
        JTextField txtBukti = new JTextField();

        txtTanggal.setBounds(230, 60, 700, 28);
        txtKegiatan.setBounds(230, 150, 700, 28);
        txtBukti.setBounds(230, 315, 570, 28);

        txtBukti.setEditable(false);

        frame.add(txtTanggal);
        frame.add(txtKegiatan);
        frame.add(txtBukti);

        // ComboBox
        String[] daftarMateri = {
            "-- Pilih materi --",
            "Materi 1",
            "Materi 2",
            "Materi 3"
        };

        JComboBox<String> cmbMateri =
                new JComboBox<>(daftarMateri);

        cmbMateri.setBounds(230, 105, 700, 28);

        frame.add(cmbMateri);

        // TextArea
        JTextArea txtHasil = new JTextArea();

        txtHasil.setLineWrap(true);
        txtHasil.setWrapStyleWord(true);

        JScrollPane scrollHasil =
                new JScrollPane(txtHasil);

        scrollHasil.setBounds(230, 195, 700, 100);

        frame.add(scrollHasil);

        // Button
        JButton btnUpload = new JButton("Pilih File");
        JButton btnCreate = new JButton("Create");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnEdit = new JButton("Edit");
        JButton btnView = new JButton("View");
        JButton btnReset = new JButton("Reset");

        btnUpload.setBounds(810, 315, 120, 28);

        btnCreate.setBounds(35, 365, 120, 35);
        btnUpdate.setBounds(170, 365, 120, 35);
        btnDelete.setBounds(305, 365, 120, 35);
        btnEdit.setBounds(440, 365, 120, 35);
        btnView.setBounds(575, 365, 120, 35);
        btnReset.setBounds(710, 365, 120, 35);

        btnUpdate.setEnabled(false);
        btnDelete.setEnabled(false);

        frame.add(btnUpload);
        frame.add(btnCreate);
        frame.add(btnUpdate);
        frame.add(btnDelete);
        frame.add(btnEdit);
        frame.add(btnView);
        frame.add(btnReset);

        // JTable
        String[] kolom = {
            "Tanggal",
            "Materi",
            "Kegiatan Utama",
            "Hasil",
            "Bukti Pekerjaan"
        };

        DefaultTableModel model =
                new DefaultTableModel(kolom, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable tabel = new JTable(model);

        JScrollPane scrollPane =
                new JScrollPane(tabel);

        scrollPane.setBounds(35, 420, 895, 350);

        frame.add(scrollPane);

        // Menyimpan file dan baris yang dipilih
        final String[] fileBukti = {""};
        final int[] selectedRow = {-1};

        // ActionListener Upload
        btnUpload.addActionListener(e -> {

            JFileChooser chooser = new JFileChooser();

            int hasil = chooser.showOpenDialog(frame);

            if (hasil == JFileChooser.APPROVE_OPTION) {

                fileBukti[0] =
                        chooser.getSelectedFile().getAbsolutePath();

                txtBukti.setText(fileBukti[0]);

            }

        });

        // ActionListener Create
        btnCreate.addActionListener(e -> {

            String tanggal = txtTanggal.getText().trim();
            String materi = cmbMateri.getSelectedItem().toString();
            String kegiatan = txtKegiatan.getText().trim();
            String hasil = txtHasil.getText().trim();

            if (tanggal.isEmpty()
                    || materi.equals("-- Pilih materi --")
                    || kegiatan.isEmpty()
                    || hasil.isEmpty()
                    || fileBukti[0].isEmpty()) {

                JOptionPane.showMessageDialog(
                    frame,
                    "Semua data harus diisi!"
                );

                return;
            }

            if (hasil.length() < 30) {

                JOptionPane.showMessageDialog(
                    frame,
                    "Hasil laporan minimal 30 karakter!"
                );

                return;
            }

            model.addRow(new Object[]{
                tanggal,
                materi,
                kegiatan,
                hasil,
                fileBukti[0]
            });

            JOptionPane.showMessageDialog(
                frame,
                "Daily Report berhasil ditambahkan!"
            );

            txtTanggal.setText("");
            cmbMateri.setSelectedIndex(0);
            txtKegiatan.setText("");
            txtHasil.setText("");
            txtBukti.setText("");
            fileBukti[0] = "";

        });

        // ActionListener Edit
        btnEdit.addActionListener(e -> {

            int row = tabel.getSelectedRow();

            if (row == -1) {

                JOptionPane.showMessageDialog(
                    frame,
                    "Pilih laporan yang ingin diedit!"
                );

                return;
            }

            selectedRow[0] = row;

            txtTanggal.setText(
                model.getValueAt(row, 0).toString()
            );

            cmbMateri.setSelectedItem(
                model.getValueAt(row, 1).toString()
            );

            txtKegiatan.setText(
                model.getValueAt(row, 2).toString()
            );

            txtHasil.setText(
                model.getValueAt(row, 3).toString()
            );

            fileBukti[0] =
                model.getValueAt(row, 4).toString();

            txtBukti.setText(fileBukti[0]);

            btnCreate.setEnabled(false);
            btnUpdate.setEnabled(true);
            btnDelete.setEnabled(true);

        });

        // ActionListener Update
        btnUpdate.addActionListener(e -> {

            String tanggal = txtTanggal.getText().trim();
            String materi = cmbMateri.getSelectedItem().toString();
            String kegiatan = txtKegiatan.getText().trim();
            String hasil = txtHasil.getText().trim();

            if (tanggal.isEmpty()
                    || materi.equals("-- Pilih materi --")
                    || kegiatan.isEmpty()
                    || hasil.isEmpty()
                    || fileBukti[0].isEmpty()) {

                JOptionPane.showMessageDialog(
                    frame,
                    "Semua data harus diisi!"
                );

                return;
            }

            if (hasil.length() < 30) {

                JOptionPane.showMessageDialog(
                    frame,
                    "Hasil laporan minimal 30 karakter!"
                );

                return;
            }

            if (selectedRow[0] != -1) {

                model.setValueAt(tanggal, selectedRow[0], 0);
                model.setValueAt(materi, selectedRow[0], 1);
                model.setValueAt(kegiatan, selectedRow[0], 2);
                model.setValueAt(hasil, selectedRow[0], 3);
                model.setValueAt(fileBukti[0], selectedRow[0], 4);

                JOptionPane.showMessageDialog(
                    frame,
                    "Daily Report berhasil diupdate!"
                );

                txtTanggal.setText("");
                cmbMateri.setSelectedIndex(0);
                txtKegiatan.setText("");
                txtHasil.setText("");
                txtBukti.setText("");

                fileBukti[0] = "";
                selectedRow[0] = -1;

                btnCreate.setEnabled(true);
                btnUpdate.setEnabled(false);
                btnDelete.setEnabled(false);

                tabel.clearSelection();

            }

        });

        // ActionListener Delete
        btnDelete.addActionListener(e -> {

            if (selectedRow[0] != -1) {

                int konfirmasi = JOptionPane.showConfirmDialog(
                    frame,
                    "Yakin ingin menghapus laporan ini?",
                    "Konfirmasi Hapus",
                    JOptionPane.YES_NO_OPTION
                );

                if (konfirmasi == JOptionPane.YES_OPTION) {

                    model.removeRow(selectedRow[0]);

                    txtTanggal.setText("");
                    cmbMateri.setSelectedIndex(0);
                    txtKegiatan.setText("");
                    txtHasil.setText("");
                    txtBukti.setText("");

                    fileBukti[0] = "";
                    selectedRow[0] = -1;

                    btnCreate.setEnabled(true);
                    btnUpdate.setEnabled(false);
                    btnDelete.setEnabled(false);

                    tabel.clearSelection();

                }

            }

        });

        // ActionListener View
        btnView.addActionListener(e -> {

            int row = tabel.getSelectedRow();

            if (row == -1) {

                JOptionPane.showMessageDialog(
                    frame,
                    "Pilih laporan terlebih dahulu!"
                );

                return;
            }

            String detail =
                    "Tanggal: " + model.getValueAt(row, 0)
                    + "\nMateri: " + model.getValueAt(row, 1)
                    + "\nKegiatan: " + model.getValueAt(row, 2)
                    + "\nHasil: " + model.getValueAt(row, 3)
                    + "\nBukti: " + model.getValueAt(row, 4);

            JOptionPane.showMessageDialog(
                frame,
                detail,
                "Detail Daily Report",
                JOptionPane.INFORMATION_MESSAGE
            );

        });

        // ActionListener Reset
        btnReset.addActionListener(e -> {

            txtTanggal.setText("");
            cmbMateri.setSelectedIndex(0);
            txtKegiatan.setText("");
            txtHasil.setText("");
            txtBukti.setText("");

            fileBukti[0] = "";
            selectedRow[0] = -1;

            btnCreate.setEnabled(true);
            btnUpdate.setEnabled(false);
            btnDelete.setEnabled(false);

            tabel.clearSelection();

        });

        frame.setVisible(true);

    }
}
