package src.main.java.FormTambahMateri;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JComboBox;
import javax.swing.table.DefaultTableModel;

public class TambahMateri {
    private static int selectedRow = -1;

    public static void main(String[] args) {
        // 1. Inisialisasi JFrame
        JFrame frame = new JFrame();
        frame.setSize(850, 650);
        frame.setTitle("Aplikasi Unggah Materi Pembelajaran");
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        // 2. Label form
        JLabel lblJudulHalaman = new JLabel("Unggah Materi Pembelajaran");
        lblJudulHalaman.setBounds(30, 15, 300, 25);
        frame.add(lblJudulHalaman);

        JLabel lblJudulMateri = new JLabel("Judul Materi / Topik Modul");
        lblJudulMateri.setBounds(30, 55, 180, 25);
        frame.add(lblJudulMateri);

        JLabel lblProgram = new JLabel("Program Sasaran");
        lblProgram.setBounds(30, 95, 180, 25);
        frame.add(lblProgram);

        JLabel lblDurasi = new JLabel("Estimasi Durasi Belajar");
        lblDurasi.setBounds(30, 135, 180, 25);
        frame.add(lblDurasi);

        JLabel lblKategori = new JLabel("Kategori / Topik Keahlian");
        lblKategori.setBounds(30, 175, 180, 25);
        frame.add(lblKategori);

        JLabel lblDeskripsi = new JLabel("Deskripsi Materi");
        lblDeskripsi.setBounds(30, 215, 250, 25);
        frame.add(lblDeskripsi);

        // 3. Komponen input
        JTextField txtJudulMateri = new JTextField();
        txtJudulMateri.setBounds(230, 55, 550, 25);
        frame.add(txtJudulMateri);

        // Dropdown Program Sasaran 
        String[] daftarProgram = {
            "Web Development",
            "Desktop Development",
            "Game Development"
        };
        JComboBox<String> cmbProgram = new JComboBox<>(daftarProgram);
        cmbProgram.setBounds(230, 95, 550, 25);
        frame.add(cmbProgram);

        // Input durasi khusus Menit (tanpa dropdown Jam/Menit)
        JTextField txtDurasi = new JTextField();
        txtDurasi.setBounds(230, 135, 120, 25);
        frame.add(txtDurasi);

        JLabel lblSatuanMenit = new JLabel("Menit");
        lblSatuanMenit.setBounds(360, 135, 60, 25);
        frame.add(lblSatuanMenit);

        String[] daftarKategori = {
            "Pemrograman Web & API",
            "UI/UX Design & Prototype",
            "Logika & Algoritma"
        };
        JComboBox<String> cmbKategori = new JComboBox<>(daftarKategori);
        cmbKategori.setBounds(230, 175, 550, 25);
        frame.add(cmbKategori);

        JTextArea txtDeskripsi = new JTextArea();
        txtDeskripsi.setLineWrap(true);
        txtDeskripsi.setWrapStyleWord(true);
        JScrollPane scrollDeskripsi = new JScrollPane(txtDeskripsi);
        scrollDeskripsi.setBounds(230, 215, 550, 75);
        frame.add(scrollDeskripsi);

        // 4. Tombol CRUD
        JButton btnCreate = new JButton("Create");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnEdit = new JButton("Edit");
        JButton btnView = new JButton("View");

        btnUpdate.setEnabled(false);
        btnDelete.setEnabled(false);

        btnCreate.setBounds(30, 310, 100, 30);
        btnUpdate.setBounds(140, 310, 100, 30);
        btnDelete.setBounds(250, 310, 100, 30);
        btnEdit.setBounds(360, 310, 100, 30);
        btnView.setBounds(470, 310, 100, 30);

        frame.add(btnCreate);
        frame.add(btnUpdate);
        frame.add(btnDelete);
        frame.add(btnEdit);
        frame.add(btnView);

        // 5. Model tabel dan JTable
        String[] kolom = {"Judul Materi", "Program", "Durasi", "Kategori", "Deskripsi"};
        DefaultTableModel model = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable tabel = new JTable(model);
        tabel.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        tabel.getColumnModel().getColumn(0).setPreferredWidth(180);
        tabel.getColumnModel().getColumn(1).setPreferredWidth(120);
        tabel.getColumnModel().getColumn(2).setPreferredWidth(90);
        tabel.getColumnModel().getColumn(3).setPreferredWidth(160);
        tabel.getColumnModel().getColumn(4).setPreferredWidth(250);

        JScrollPane scrollPane = new JScrollPane(tabel);
        scrollPane.setBounds(30, 365, 750, 220);
        frame.add(scrollPane);

        // 6. Event Create: menambahkan materi
        btnCreate.addActionListener(e -> {
            String judul = txtJudulMateri.getText().trim();
            String program = cmbProgram.getSelectedItem().toString();
            String durasiInput = txtDurasi.getText().trim();
            String kategori = cmbKategori.getSelectedItem().toString();
            String deskripsi = txtDeskripsi.getText().trim();

            if (judul.isEmpty() || durasiInput.isEmpty() || deskripsi.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Semua data materi harus diisi!");
                return;
            }

            // Validasi agar durasi berupa angka menit yang valid
            int menit;
            try {
                menit = Integer.parseInt(durasiInput);
                if (menit <= 0) {
                    JOptionPane.showMessageDialog(frame, "Durasi belajar harus lebih dari 0 menit!");
                    return;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Estimasi durasi harus diisi angka (dalam menit)!");
                return;
            }

            String durasiFormat = menit + " Menit";

            model.addRow(new Object[]{judul, program, durasiFormat, kategori, deskripsi});
            txtJudulMateri.setText("");
            cmbProgram.setSelectedIndex(0);
            txtDurasi.setText("");
            cmbKategori.setSelectedIndex(0);
            txtDeskripsi.setText("");

            JOptionPane.showMessageDialog(frame, "Materi berhasil ditambahkan!");
        });

        // 7. Event Edit: mengambil data tabel ke form
        btnEdit.addActionListener(e -> {
            int row = tabel.getSelectedRow();

            if (row != -1) {
                selectedRow = row;
                txtJudulMateri.setText(model.getValueAt(row, 0).toString());
                cmbProgram.setSelectedItem(model.getValueAt(row, 1).toString());

                // Menghapus teks " Menit" agar kembali menjadi angka murni di text field
                String durasiTabel = model.getValueAt(row, 2).toString().replace(" Menit", "");
                txtDurasi.setText(durasiTabel);

                cmbKategori.setSelectedItem(model.getValueAt(row, 3).toString());
                txtDeskripsi.setText(model.getValueAt(row, 4).toString());

                btnCreate.setEnabled(false);
                btnUpdate.setEnabled(true);
                btnDelete.setEnabled(true);
            } else {
                JOptionPane.showMessageDialog(frame, "Pilih materi pada tabel terlebih dahulu!");
            }
        });

        // 8. Event Update: memperbarui materi
        btnUpdate.addActionListener(e -> {
            if (selectedRow != -1) {
                String judul = txtJudulMateri.getText().trim();
                String program = cmbProgram.getSelectedItem().toString();
                String durasiInput = txtDurasi.getText().trim();
                String kategori = cmbKategori.getSelectedItem().toString();
                String deskripsi = txtDeskripsi.getText().trim();

                if (judul.isEmpty() || durasiInput.isEmpty() || deskripsi.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Semua data materi harus diisi!");
                    return;
                }

                int menit;
                try {
                    menit = Integer.parseInt(durasiInput);
                    if (menit <= 0) {
                        JOptionPane.showMessageDialog(frame, "Durasi belajar harus lebih dari 0 menit!");
                        return;
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Estimasi durasi harus diisi angka (dalam menit)!");
                    return;
                }

                String durasiFormat = menit + " Menit";

                model.setValueAt(judul, selectedRow, 0);
                model.setValueAt(program, selectedRow, 1);
                model.setValueAt(durasiFormat, selectedRow, 2);
                model.setValueAt(kategori, selectedRow, 3);
                model.setValueAt(deskripsi, selectedRow, 4);

                resetForm(txtJudulMateri, cmbProgram, txtDurasi, cmbKategori,
                          txtDeskripsi, btnCreate, btnUpdate, btnDelete);

                JOptionPane.showMessageDialog(frame, "Materi berhasil diperbarui!");
            }
        });

        // 9. Event Delete: menghapus materi
        btnDelete.addActionListener(e -> {
            if (selectedRow != -1) {
                int konfirmasi = JOptionPane.showConfirmDialog(
                    frame, "Apakah kamu yakin ingin menghapus materi ini?",
                    "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION
                );

                if (konfirmasi == JOptionPane.YES_OPTION) {
                    model.removeRow(selectedRow);
                    resetForm(txtJudulMateri, cmbProgram, txtDurasi, cmbKategori,
                              txtDeskripsi, btnCreate, btnUpdate, btnDelete);
                }
            }
        });

        // 10. Event View: menampilkan detail materi
        btnView.addActionListener(e -> {
            int row = tabel.getSelectedRow();

            if (row != -1) {
                String detail = "Judul Materi : " + model.getValueAt(row, 0)
                    + "\nProgram Sasaran : " + model.getValueAt(row, 1)
                    + "\nEstimasi Durasi : " + model.getValueAt(row, 2)
                    + "\nKategori : " + model.getValueAt(row, 3)
                    + "\nDeskripsi : " + model.getValueAt(row, 4);

                JOptionPane.showMessageDialog(
                    frame, detail, "Detail Materi", JOptionPane.INFORMATION_MESSAGE
                );
            } else {
                JOptionPane.showMessageDialog(frame, "Pilih materi pada tabel terlebih dahulu!");
            }
        });

        // 11. Menampilkan JFrame
        frame.setVisible(true);
    }

    // Method untuk mengosongkan form setelah Update atau Delete
    private static void resetForm(
        JTextField txtJudulMateri, JComboBox<String> cmbProgram, JTextField txtDurasi,
        JComboBox<String> cmbKategori, JTextArea txtDeskripsi,
        JButton btnCreate, JButton btnUpdate, JButton btnDelete
    ) {
        txtJudulMateri.setText("");
        cmbProgram.setSelectedIndex(0);
        txtDurasi.setText("");
        cmbKategori.setSelectedIndex(0);
        txtDeskripsi.setText("");
        selectedRow = -1;

        btnCreate.setEnabled(true);
        btnUpdate.setEnabled(false);
        btnDelete.setEnabled(false);
    }
}