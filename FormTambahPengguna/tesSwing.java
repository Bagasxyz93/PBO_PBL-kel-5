package FormTambahPengguna;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class tesSwing {
    // Variabel global agar bisa diakses di dalam event listener
    private static DefaultTableModel model;
    private static JTable tabel;
    private static int selectedRow = -1;

    public static void main(String[] args) {
        // 1. Membuat JFrame (Window) dengan ukuran lebih luas untuk data PBL
        JFrame frame = new JFrame();
        frame.setSize(620, 480);
        frame.setTitle("SI-IN : Kelola Data Pengguna (Siswa & Mentor)");
        frame.setLocationRelativeTo(null); // di tengah layar[cite: 7]
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null); // null untuk set posisi manual[cite: 8]

        // 2. Membuat JLabel & Field untuk Form Pengguna
        JLabel lblTipe = new JLabel("Tipe User");
        lblTipe.setBounds(30, 25, 100, 25);
        frame.add(lblTipe);

        // Pilihan Tipe User (Siswa atau Mentor sesuai mockup PBL)
        String[] pilihanTipe = { "Siswa", "Mentor" };
        JComboBox<String> cmbTipe = new JComboBox<>(pilihanTipe);
        cmbTipe.setBounds(140, 25, 200, 25);
        frame.add(cmbTipe);

        JLabel lblNama = new JLabel("Nama Lengkap");
        lblNama.setBounds(30, 60, 100, 25);
        frame.add(lblNama);

        JTextField txtNama = new JTextField();
        txtNama.setBounds(140, 60, 240, 25);
        frame.add(txtNama);

        JLabel lblNomorID = new JLabel("NIS / NIP");
        lblNomorID.setBounds(30, 95, 100, 25);
        frame.add(lblNomorID);

        JTextField txtNomorID = new JTextField();
        txtNomorID.setBounds(140, 95, 240, 25);
        frame.add(txtNomorID);

        JLabel lblKategori = new JLabel("Program / Bidang");
        lblKategori.setBounds(30, 130, 110, 25);
        frame.add(lblKategori);

        // Pilihan Program Keahlian / Bidang Peminatan
        String[] pilihanBidang = { "Web Development", "Desktop Development", "Computer Networking" };
        JComboBox<String> cmbBidang = new JComboBox<>(pilihanBidang);
        cmbBidang.setBounds(140, 130, 240, 25);
        frame.add(cmbBidang);

        // 3. Membuat Tombol CRUD[cite: 8]
        JButton btnCreate = new JButton("Tambah Data");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Hapus");
        JButton btnEdit = new JButton("Edit");
        JButton btnView = new JButton("Detail");

        btnUpdate.setEnabled(false);
        btnDelete.setEnabled(false);

        btnCreate.setBounds(30, 175, 115, 30);
        btnUpdate.setBounds(155, 175, 100, 30);
        btnDelete.setBounds(265, 175, 100, 30);

        frame.add(btnCreate);
        frame.add(btnUpdate);
        frame.add(btnDelete);

        // 4. Membuat JTable dan JScrollPane untuk menampilkan data[cite: 11]
        // Kolom disesuaikan dengan data tabel pada mockup PBL (Tipe, Nama, NIS/NIP, Program/Bidang)
        String[] kolom = { "Tipe", "Nama Lengkap", "NIS / NIP", "Program / Bidang" };
        model = new DefaultTableModel(kolom, 0) {
            @Override // Agar tabel tidak bisa di-edit langsung dari sel[cite: 14]
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabel = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(tabel);
        scrollPane.setBounds(30, 225, 430, 180);
        frame.add(scrollPane);

        // Tombol tambahan di samping tabel (Edit & View Detail)[cite: 11]
        btnEdit.setBounds(475, 225, 100, 30);
        btnView.setBounds(475, 265, 100, 30);
        frame.add(btnEdit);
        frame.add(btnView);

        // ==========================================
        // EVENT / AKSI TOMBOL (ActionListener)
        // ==========================================

        // Aksi Tombol CREATE (Tambah Data & Validasi Sederhana)[cite: 13, 14]
        btnCreate.addActionListener(e -> {
            String tipe = cmbTipe.getSelectedItem().toString();
            String nama = txtNama.getText().trim();
            String nomorID = txtNomorID.getText().trim();
            String bidang = cmbBidang.getSelectedItem().toString();

            // Validator Sederhana: Cek form kosong[cite: 13]
            if (nama.isEmpty() || nomorID.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Nama dan NIS/NIP harus diisi!");
                return;
            }

            // Validator Sederhana: Cek NIS/NIP harus berupa angka[cite: 13]
            try {
                Long.parseLong(nomorID);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "NIS / NIP harus berupa angka!");
                return;
            }

            // Menambahkan data ke baris tabel[cite: 14]
            model.addRow(new Object[] { tipe, nama, nomorID, bidang });

            // Reset form input
            txtNama.setText("");
            txtNomorID.setText("");
            JOptionPane.showMessageDialog(frame, "Data pengguna berhasil ditambahkan!");
        });

        // Aksi Tombol EDIT (Mengambil data dari tabel ke Form)[cite: 12, 16]
        btnEdit.addActionListener(e -> {
            int row = tabel.getSelectedRow();
            if (row != -1) {
                selectedRow = row;
                cmbTipe.setSelectedItem(model.getValueAt(row, 0).toString());
                txtNama.setText(model.getValueAt(row, 1).toString());
                txtNomorID.setText(model.getValueAt(row, 2).toString());
                cmbBidang.setSelectedItem(model.getValueAt(row, 3).toString());

                // Mengatur status tombol aktif/nonaktif sesuai modul[cite: 12]
                btnCreate.setEnabled(false);
                btnUpdate.setEnabled(true);
                btnDelete.setEnabled(true);
            } else {
                JOptionPane.showMessageDialog(frame, "Pilih baris data yang ingin di-edit terlebih dahulu!");
            }
        });

        // Aksi Tombol UPDATE (Memperbarui data yang dipilih)[cite: 17]
        btnUpdate.addActionListener(e -> {
            if (selectedRow != -1) {
                String tipe = cmbTipe.getSelectedItem().toString();
                String nama = txtNama.getText().trim();
                String nomorID = txtNomorID.getText().trim();
                String bidang = cmbBidang.getSelectedItem().toString();

                model.setValueAt(tipe, selectedRow, 0);
                model.setValueAt(nama, selectedRow, 1);
                model.setValueAt(nomorID, selectedRow, 2);
                model.setValueAt(bidang, selectedRow, 3);

                JOptionPane.showMessageDialog(frame, "Data berhasil diperbarui!");

                // Reset form & tombol
                txtNama.setText("");
                txtNomorID.setText("");
                btnCreate.setEnabled(true);
                btnUpdate.setEnabled(false);
                btnDelete.setEnabled(false);
                selectedRow = -1;
            }
        });

        // Aksi Tombol DELETE (Menghapus baris tabel)
        btnDelete.addActionListener(e -> {
            int row = tabel.getSelectedRow();
            if (row != -1) {
                model.removeRow(row);
                txtNama.setText("");
                txtNomorID.setText("");
                btnCreate.setEnabled(true);
                btnUpdate.setEnabled(false);
                btnDelete.setEnabled(false);
                JOptionPane.showMessageDialog(frame, "Data berhasil dihapus!");
            } else {
                JOptionPane.showMessageDialog(frame, "Pilih baris yang ingin dihapus!");
            }
        });

        // Aksi Tombol VIEW (Menampilkan detail data di baris yang diklik)[cite: 15]
        btnView.addActionListener(e -> {
            int row = tabel.getSelectedRow();
            if (row != -1) {
                String tipe = model.getValueAt(row, 0).toString();
                String nama = model.getValueAt(row, 1).toString();
                String nomorID = model.getValueAt(row, 2).toString();
                String bidang = model.getValueAt(row, 3).toString();

                JOptionPane.showMessageDialog(
                        frame,
                        "--- Detail Pengguna SI-IN ---\n" +
                                "Tipe User : " + tipe + "\n" +
                                "Nama      : " + nama + "\n" +
                                "NIS/NIP   : " + nomorID + "\n" +
                                "Program   : " + bidang,
                        "Informasi Detail",
                        JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(frame, "Pilih baris data terlebih dahulu!");
            }
        });

        // Menampilkan Frame di layar[cite: 7]
        frame.setVisible(true);
    }
}