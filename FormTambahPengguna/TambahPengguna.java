package FormTambahPengguna;

import java.awt.CardLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;

public class TambahPengguna {
    private static DefaultTableModel model;
    private static JTable tabel;
    private static int selectedRow = -1;

    // Menyimpan data sementara saat pindah dari Halaman 1 ke Halaman 2
    private static String tempTipe;
    private static String tempNama;
    private static String tempNomorID;
    private static String tempBidang;

    public static void main(String[] args) {
        JFrame frame = new JFrame();
        frame.setSize(820, 540);
        frame.setTitle("SI-IN : Kelola Data Pengguna (Siswa & Mentor)");
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // CardLayout untuk berpindah antar form/halaman
        CardLayout cardLayout = new CardLayout();
        JPanel mainPanel = new JPanel(cardLayout);

        // ==========================================================
        // HALAMAN 1: FORM DATA PENGGUNA & TABEL CRUD
        // ==========================================================
        JPanel panelFormData = new JPanel(null);

        JLabel lblTipe = new JLabel("Tipe User");
        lblTipe.setBounds(30, 25, 120, 25);
        panelFormData.add(lblTipe);

        String[] pilihanTipe = { "Siswa", "Mentor" };
        JComboBox<String> cmbTipe = new JComboBox<>(pilihanTipe);
        cmbTipe.setBounds(160, 25, 220, 25);
        panelFormData.add(cmbTipe);

        JLabel lblNama = new JLabel("Nama Lengkap");
        lblNama.setBounds(30, 60, 120, 25);
        panelFormData.add(lblNama);

        JTextField txtNama = new JTextField();
        txtNama.setBounds(160, 60, 320, 25);
        panelFormData.add(txtNama);

        JLabel lblNomorID = new JLabel("NIS / NIP");
        lblNomorID.setBounds(30, 95, 120, 25);
        panelFormData.add(lblNomorID);

        JTextField txtNomorID = new JTextField();
        txtNomorID.setBounds(160, 95, 320, 25);
        panelFormData.add(txtNomorID);

        JLabel lblKategori = new JLabel("Program / Bidang");
        lblKategori.setBounds(30, 130, 125, 25);
        panelFormData.add(lblKategori);

        String[] pilihanBidang = { "Web Development", "Desktop Development", "Computer Networking" };
        JComboBox<String> cmbBidang = new JComboBox<>(pilihanBidang);
        cmbBidang.setBounds(160, 130, 320, 25);
        panelFormData.add(cmbBidang);

        // Tombol CRUD
        JButton btnNextAkun = new JButton("Lanjut ke Akun →");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Hapus");
        JButton btnEdit = new JButton("Edit");
        JButton btnView = new JButton("Detail");

        btnUpdate.setEnabled(false);
        btnDelete.setEnabled(false);

        btnNextAkun.setBounds(30, 175, 155, 30);
        btnUpdate.setBounds(195, 175, 100, 30);
        btnDelete.setBounds(305, 175, 100, 30);

        panelFormData.add(btnNextAkun);
        panelFormData.add(btnUpdate);
        panelFormData.add(btnDelete);

        // Kolom tabel: password disembunyikan (hanya disimpan di model sebagai data internal)
        String[] kolom = {
            "Tipe", "Nama Lengkap", "NIS / NIP", "Program / Bidang",
            "Username", "Status Akun", "Password"
        };
        model = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabel = new JTable(model);
        // Matikan auto resize agar kolom punya lebar tetap dan bisa di-scroll horizontal saat teks panjang
        tabel.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        // Sembunyikan kolom Password (index 6) dari tampilan visual tabel
        tabel.removeColumn(tabel.getColumnModel().getColumn(6));

        // Atur lebar tiap kolom yang tampil (index 0 s/d 5)
        TableColumnModel columnModel = tabel.getColumnModel();
        columnModel.getColumn(0).setPreferredWidth(90);   // Tipe
        columnModel.getColumn(1).setPreferredWidth(220);  // Nama Lengkap
        columnModel.getColumn(2).setPreferredWidth(150);  // NIS / NIP
        columnModel.getColumn(3).setPreferredWidth(180);  // Program / Bidang
        columnModel.getColumn(4).setPreferredWidth(150);  // Username
        columnModel.getColumn(5).setPreferredWidth(110);  // Status Akun

        JScrollPane scrollPane = new JScrollPane(
                tabel,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED
        );
        scrollPane.setBounds(30, 225, 635, 245);
        panelFormData.add(scrollPane);

        btnEdit.setBounds(680, 225, 100, 30);
        btnView.setBounds(680, 265, 100, 30);
        panelFormData.add(btnEdit);
        panelFormData.add(btnView);

        // ==========================================================
        // HALAMAN 2: KREDENSIAL AKUN & HAK AKSES (BAGIAN 2 DARI 2)
        // ==========================================================
        JPanel panelFormAkun = new JPanel(null);

        JLabel lblJudulAkun = new JLabel("Kredensial Akun & Hak Akses (Bagian 2 dari 2)");
        lblJudulAkun.setBounds(30, 25, 400, 25);
        panelFormAkun.add(lblJudulAkun);

        JLabel lblInfoUser = new JLabel("Pengguna: -");
        lblInfoUser.setBounds(30, 52, 740, 25);
        panelFormAkun.add(lblInfoUser);

        JLabel lblUsername = new JLabel("Username SI-IN");
        lblUsername.setBounds(30, 95, 140, 25);
        panelFormAkun.add(lblUsername);

        JTextField txtUsername = new JTextField();
        txtUsername.setBounds(180, 95, 300, 25);
        panelFormAkun.add(txtUsername);

        JLabel lblHintUser = new JLabel("Hanya huruf kecil dan angka tanpa spasi.");
        lblHintUser.setBounds(180, 120, 340, 20);
        panelFormAkun.add(lblHintUser);

        JLabel lblPassword = new JLabel("Kata Sandi / Password");
        lblPassword.setBounds(30, 155, 145, 25);
        panelFormAkun.add(lblPassword);

        JPasswordField txtPassword = new JPasswordField();
        txtPassword.setBounds(180, 155, 300, 25);
        panelFormAkun.add(txtPassword);

        JLabel lblHintPass = new JLabel("Minimal 8 karakter.");
        lblHintPass.setBounds(180, 180, 220, 20);
        panelFormAkun.add(lblHintPass);

        JLabel lblKonfirmasi = new JLabel("Konfirmasi Kata Sandi");
        lblKonfirmasi.setBounds(30, 215, 145, 25);
        panelFormAkun.add(lblKonfirmasi);

        JPasswordField txtKonfirmasi = new JPasswordField();
        txtKonfirmasi.setBounds(180, 215, 300, 25);
        panelFormAkun.add(txtKonfirmasi);

        JLabel lblStatus = new JLabel("Status Akun");
        lblStatus.setBounds(30, 255, 140, 25);
        panelFormAkun.add(lblStatus);

        JRadioButton rbAktif = new JRadioButton("Aktif", true);
        rbAktif.setBounds(180, 255, 80, 25);
        JRadioButton rbNonAktif = new JRadioButton("Non-Aktif");
        rbNonAktif.setBounds(265, 255, 100, 25);

        ButtonGroup statusGroup = new ButtonGroup();
        statusGroup.add(rbAktif);
        statusGroup.add(rbNonAktif);

        panelFormAkun.add(rbAktif);
        panelFormAkun.add(rbNonAktif);

        JButton btnKembali = new JButton("← Kembali");
        btnKembali.setBounds(30, 315, 120, 32);
        panelFormAkun.add(btnKembali);

        JButton btnSimpanFinal = new JButton("Simpan Data Pengguna");
        btnSimpanFinal.setBounds(165, 315, 185, 32);
        panelFormAkun.add(btnSimpanFinal);

        // Daftarkan kedua halaman ke CardLayout
        mainPanel.add(panelFormData, "FORM_DATA");
        mainPanel.add(panelFormAkun, "FORM_AKUN");
        frame.add(mainPanel);

        // ==========================================================
        // EVENT / AKSI TOMBOL
        // ==========================================================

        // Validasi Form Data lalu pindah ke Halaman 2 (Kredensial Akun)
        btnNextAkun.addActionListener(e -> {
            String tipe = cmbTipe.getSelectedItem().toString();
            String nama = txtNama.getText().trim();
            String nomorID = txtNomorID.getText().trim();
            String bidang = cmbBidang.getSelectedItem().toString();

            if (nama.isEmpty() || nomorID.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Nama dan NIS/NIP harus diisi!");
                return;
            }

            try {
                Long.parseLong(nomorID);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "NIS / NIP harus berupa angka!");
                return;
            }

            tempTipe = tipe;
            tempNama = nama;
            tempNomorID = nomorID;
            tempBidang = bidang;

            lblInfoUser.setText("Pengguna: " + tempNama + " (" + tempTipe + " - " + tempBidang + ")");
            txtUsername.setText("");
            txtPassword.setText("");
            txtKonfirmasi.setText("");
            rbAktif.setSelected(true);

            cardLayout.show(mainPanel, "FORM_AKUN");
        });

        // Kembali ke Halaman 1 tanpa menyimpan
        btnKembali.addActionListener(e -> cardLayout.show(mainPanel, "FORM_DATA"));

        // Validasi Kredensial Akun lalu simpan semua data ke JTable & kembali ke Halaman 1
        btnSimpanFinal.addActionListener(e -> {
            String username = txtUsername.getText().trim();
            String password = new String(txtPassword.getPassword());
            String konfirmasi = new String(txtKonfirmasi.getPassword());
            String statusAkun = rbAktif.isSelected() ? "Aktif" : "Non-Aktif";

            if (username.isEmpty() || password.isEmpty() || konfirmasi.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Username, Kata Sandi, dan Konfirmasi Kata Sandi harus diisi!");
                return;
            }

            // Huruf kecil dan angka saja tanpa spasi
            if (!username.matches("^[a-z0-9]+$")) {
                JOptionPane.showMessageDialog(frame, "Username hanya boleh berisi huruf kecil dan angka tanpa spasi!");
                return;
            }

            if (password.length() < 8) {
                JOptionPane.showMessageDialog(frame, "Kata sandi minimal 8 karakter!");
                return;
            }

            if (!password.equals(konfirmasi)) {
                JOptionPane.showMessageDialog(frame, "Konfirmasi kata sandi tidak sama!");
                return;
            }

            model.addRow(new Object[] {
                tempTipe, tempNama, tempNomorID, tempBidang,
                username, statusAkun, password
            });

            // Reset form Halaman 1
            txtNama.setText("");
            txtNomorID.setText("");
            cmbTipe.setSelectedIndex(0);
            cmbBidang.setSelectedIndex(0);

            JOptionPane.showMessageDialog(frame, "Data pengguna & kredensial akun berhasil ditambahkan!");
            cardLayout.show(mainPanel, "FORM_DATA");
        });

        // Aksi Tombol EDIT
        btnEdit.addActionListener(e -> {
            int row = tabel.getSelectedRow();
            if (row != -1) {
                selectedRow = row;
                cmbTipe.setSelectedItem(model.getValueAt(row, 0).toString());
                txtNama.setText(model.getValueAt(row, 1).toString());
                txtNomorID.setText(model.getValueAt(row, 2).toString());
                cmbBidang.setSelectedItem(model.getValueAt(row, 3).toString());

                btnNextAkun.setEnabled(false);
                btnUpdate.setEnabled(true);
                btnDelete.setEnabled(true);
            } else {
                JOptionPane.showMessageDialog(frame, "Pilih baris data yang ingin di-edit terlebih dahulu!");
            }
        });

        // Aksi Tombol UPDATE
        btnUpdate.addActionListener(e -> {
            if (selectedRow != -1) {
                String tipe = cmbTipe.getSelectedItem().toString();
                String nama = txtNama.getText().trim();
                String nomorID = txtNomorID.getText().trim();
                String bidang = cmbBidang.getSelectedItem().toString();

                if (nama.isEmpty() || nomorID.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Nama dan NIS/NIP harus diisi!");
                    return;
                }

                try {
                    Long.parseLong(nomorID);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "NIS / NIP harus berupa angka!");
                    return;
                }

                model.setValueAt(tipe, selectedRow, 0);
                model.setValueAt(nama, selectedRow, 1);
                model.setValueAt(nomorID, selectedRow, 2);
                model.setValueAt(bidang, selectedRow, 3);

                JOptionPane.showMessageDialog(frame, "Data berhasil diperbarui!");

                txtNama.setText("");
                txtNomorID.setText("");
                btnNextAkun.setEnabled(true);
                btnUpdate.setEnabled(false);
                btnDelete.setEnabled(false);
                selectedRow = -1;
            }
        });

        // Aksi Tombol DELETE
        btnDelete.addActionListener(e -> {
            int row = tabel.getSelectedRow();
            if (row != -1) {
                model.removeRow(row);
                txtNama.setText("");
                txtNomorID.setText("");
                btnNextAkun.setEnabled(true);
                btnUpdate.setEnabled(false);
                btnDelete.setEnabled(false);
                selectedRow = -1;
                JOptionPane.showMessageDialog(frame, "Data berhasil dihapus!");
            } else {
                JOptionPane.showMessageDialog(frame, "Pilih baris yang ingin dihapus!");
            }
        });

        // Aksi Tombol VIEW
        btnView.addActionListener(e -> {
            int row = tabel.getSelectedRow();
            if (row != -1) {
                String tipe = model.getValueAt(row, 0).toString();
                String nama = model.getValueAt(row, 1).toString();
                String nomorID = model.getValueAt(row, 2).toString();
                String bidang = model.getValueAt(row, 3).toString();
                String username = model.getValueAt(row, 4).toString();
                String statusAkun = model.getValueAt(row, 5).toString();

                JOptionPane.showMessageDialog(
                        frame,
                        "--- Detail Pengguna SI-IN ---\n" +
                                "Tipe User   : " + tipe + "\n" +
                                "Nama        : " + nama + "\n" +
                                "NIS/NIP     : " + nomorID + "\n" +
                                "Program     : " + bidang + "\n" +
                                "Username    : " + username + "\n" +
                                "Status Akun : " + statusAkun,
                        "Informasi Detail",
                        JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(frame, "Pilih baris data terlebih dahulu!");
            }
        });

        frame.setVisible(true);
    }
}