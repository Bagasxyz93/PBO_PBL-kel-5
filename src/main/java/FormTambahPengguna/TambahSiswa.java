package FormTambahPengguna;

import Backend.DBHelper;
import FormLogin.JframeAdmin;
import java.awt.CardLayout;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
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

public class TambahSiswa {
    private static final String TIPE_USER = "Siswa";

    private static class ProgramItem {
        final int id;
        final String nama;

        ProgramItem(int id, String nama) {
            this.id = id;
            this.nama = nama;
        }

        @Override
        public String toString() {
            return nama;
        }
    }

    private static DefaultTableModel model;
    private static JTable tabel;
    private static JComboBox<ProgramItem> cmbProgram;

    // Menyimpan id user (peserta_id) per baris tabel agar mudah dipakai saat Update / Hapus
    private static final List<Integer> rowUserIds = new ArrayList<>();
    private static int selectedRow = -1;
    private static int selectedUserId = -1;

    // Menyimpan data sementara saat pindah dari Halaman 1 ke Halaman 2
    private static String tempNama;
    private static String tempNis;
    private static ProgramItem tempProgram;

    private static void muatDaftarProgram() {
        cmbProgram.removeAllItems();
        String sql = "SELECT id, nama_program FROM program ORDER BY id ASC";

        try (
            Connection c = DBHelper.getConnection();
            PreparedStatement ps = c.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {
            while (rs.next()) {
                cmbProgram.addItem(new ProgramItem(
                    rs.getInt("id"),
                    rs.getString("nama_program")
                ));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Gagal memuat daftar program: " + ex.getMessage());
        }
    }

    private static void pilihProgramDiCombo(String namaProgram) {
        if (namaProgram == null) return;
        for (int i = 0; i < cmbProgram.getItemCount(); i++) {
            ProgramItem item = cmbProgram.getItemAt(i);
            if (item != null && namaProgram.equalsIgnoreCase(item.nama)) {
                cmbProgram.setSelectedIndex(i);
                return;
            }
        }
    }

    private static void muatDataSiswaDariDb() {
        model.setRowCount(0);
        rowUserIds.clear();

        String sql =
            "SELECT DISTINCT ON (id) id, nama, nisn, nama_program, username, status_akun " +
            "FROM view_data_peserta " +
            "ORDER BY id ASC";

        try (
            Connection c = DBHelper.getConnection();
            PreparedStatement ps = c.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {
            while (rs.next()) {
                int id = rs.getInt("id");
                String nama = rs.getString("nama");
                String nisn = rs.getString("nisn");
                String namaProgram = rs.getString("nama_program");
                String username = rs.getString("username");
                String statusAkun = rs.getString("status_akun");

                rowUserIds.add(id);
                model.addRow(new Object[] {
                    nama != null ? nama : "",
                    nisn != null ? nisn : "",
                    namaProgram != null ? namaProgram : "-",
                    username != null ? username : "",
                    statusAkun != null ? statusAkun : "aktif"
                });
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Gagal memuat data siswa dari database: " + ex.getMessage());
        }
    }

    private static boolean simpanSiswaKeDb(
            String nama,
            String nisn,
            int programId,
            String username,
            String password,
            String statusAkun
    ) {
        String emailDefault = username + "@siswa.siin.local";
        String statusDb = statusAkun.toLowerCase();

        String insertUserSql =
            "INSERT INTO users (nama, username, email, password, role, nisn, status_akun) " +
            "VALUES (?, ?, ?, crypt(?, gen_salt('bf')), 'peserta', ?, ?) " +
            "RETURNING id";

        String insertRelasiSql =
            "INSERT INTO peserta_program (peserta_id, program_id, tanggal_daftar, status) " +
            "VALUES (?, ?, CURRENT_DATE, 'Aktif')";

        try (Connection c = DBHelper.getConnection()) {
            c.setAutoCommit(false);

            int userId = -1;
            try (PreparedStatement psUser = c.prepareStatement(insertUserSql)) {
                psUser.setString(1, nama);
                psUser.setString(2, username);
                psUser.setString(3, emailDefault);
                psUser.setString(4, password);
                psUser.setString(5, nisn);
                psUser.setString(6, statusDb);

                try (ResultSet rs = psUser.executeQuery()) {
                    if (rs.next()) {
                        userId = rs.getInt("id");
                    }
                }
            }

            if (userId == -1) {
                c.rollback();
                return false;
            }

            try (PreparedStatement psRelasi = c.prepareStatement(insertRelasiSql)) {
                psRelasi.setInt(1, userId);
                psRelasi.setInt(2, programId);
                psRelasi.executeUpdate();
            }

            c.commit();
            return true;
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Gagal menyimpan data siswa ke database: " + ex.getMessage());
            return false;
        }
    }

    private static boolean updateSiswaDiDb(int userId, String nama, String nisn, int programId) {
        String updateUserSql = "UPDATE users SET nama = ?, nisn = ?, updated_at = NOW() WHERE id = ?";
        String updateRelasiSql = "UPDATE peserta_program SET program_id = ? WHERE peserta_id = ?";

        try (Connection c = DBHelper.getConnection()) {
            c.setAutoCommit(false);

            try (PreparedStatement psUser = c.prepareStatement(updateUserSql)) {
                psUser.setString(1, nama);
                psUser.setString(2, nisn);
                psUser.setInt(3, userId);
                psUser.executeUpdate();
            }

            try (PreparedStatement psRelasi = c.prepareStatement(updateRelasiSql)) {
                psRelasi.setInt(1, programId);
                psRelasi.setInt(2, userId);
                int updatedRows = psRelasi.executeUpdate();

                if (updatedRows == 0) {
                    String insertRelasiSql =
                        "INSERT INTO peserta_program (peserta_id, program_id, tanggal_daftar, status) " +
                        "VALUES (?, ?, CURRENT_DATE, 'Aktif')";
                    try (PreparedStatement psIns = c.prepareStatement(insertRelasiSql)) {
                        psIns.setInt(1, userId);
                        psIns.setInt(2, programId);
                        psIns.executeUpdate();
                    }
                }
            }

            c.commit();
            return true;
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Gagal memperbarui data siswa: " + ex.getMessage());
            return false;
        }
    }

    private static boolean hapusSiswaDiDb(int userId) {
        String deleteRelasiSql = "DELETE FROM peserta_program WHERE peserta_id = ?";
        String deleteUserSql = "DELETE FROM users WHERE id = ?";

        try (Connection c = DBHelper.getConnection()) {
            c.setAutoCommit(false);

            try (PreparedStatement psRelasi = c.prepareStatement(deleteRelasiSql)) {
                psRelasi.setInt(1, userId);
                psRelasi.executeUpdate();
            }

            try (PreparedStatement psUser = c.prepareStatement(deleteUserSql)) {
                psUser.setInt(1, userId);
                psUser.executeUpdate();
            }

            c.commit();
            return true;
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Gagal menghapus data siswa: " + ex.getMessage());
            return false;
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame();
        frame.setSize(820, 540);
        frame.setTitle("SI-IN : Kelola Data Siswa");
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        CardLayout cardLayout = new CardLayout();
        JPanel mainPanel = new JPanel(cardLayout);

        // ==========================================================
        // HALAMAN 1: FORM DATA SISWA & TABEL CRUD
        // ==========================================================
        JPanel panelFormData = new JPanel(null);

        JButton btnDashboard = new JButton("← Dashboard");
        btnDashboard.setBounds(655, 20, 125, 30);
        panelFormData.add(btnDashboard);

        JLabel lblNama = new JLabel("Nama Lengkap");
        lblNama.setBounds(30, 30, 125, 25);
        panelFormData.add(lblNama);

        JTextField txtNama = new JTextField();
        txtNama.setBounds(165, 30, 320, 25);
        panelFormData.add(txtNama);

        JLabel lblNis = new JLabel("NIS / NISN");
        lblNis.setBounds(30, 68, 125, 25);
        panelFormData.add(lblNis);

        JTextField txtNis = new JTextField();
        txtNis.setBounds(165, 68, 320, 25);
        panelFormData.add(txtNis);

        JLabel lblProgram = new JLabel("Program");
        lblProgram.setBounds(30, 106, 125, 25);
        panelFormData.add(lblProgram);

        cmbProgram = new JComboBox<>();
        cmbProgram.setBounds(165, 106, 320, 25);
        panelFormData.add(cmbProgram);

        // Tombol CRUD
        JButton btnNextAkun = new JButton("Lanjut ke Akun →");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Hapus");
        JButton btnEdit = new JButton("Edit");
        JButton btnView = new JButton("Detail");

        btnUpdate.setEnabled(false);
        btnDelete.setEnabled(false);

        btnNextAkun.setBounds(30, 155, 155, 30);
        btnUpdate.setBounds(195, 155, 100, 30);
        btnDelete.setBounds(305, 155, 100, 30);

        panelFormData.add(btnNextAkun);
        panelFormData.add(btnUpdate);
        panelFormData.add(btnDelete);

        String[] kolom = {
            "Nama Lengkap", "NIS / NISN", "Program",
            "Username", "Status Akun"
        };
        model = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabel = new JTable(model);
        tabel.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        TableColumnModel columnModel = tabel.getColumnModel();
        columnModel.getColumn(0).setPreferredWidth(210); // Nama Lengkap
        columnModel.getColumn(1).setPreferredWidth(140); // NIS / NISN
        columnModel.getColumn(2).setPreferredWidth(190); // Program
        columnModel.getColumn(3).setPreferredWidth(140); // Username
        columnModel.getColumn(4).setPreferredWidth(110); // Status Akun

        JScrollPane scrollPane = new JScrollPane(
                tabel,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED
        );
        scrollPane.setBounds(30, 205, 635, 265);
        panelFormData.add(scrollPane);

        btnEdit.setBounds(680, 205, 100, 30);
        btnView.setBounds(680, 245, 100, 30);
        panelFormData.add(btnEdit);
        panelFormData.add(btnView);

        // ==========================================================
        // HALAMAN 2: KREDENSIAL AKUN SISWA (BAGIAN 2 DARI 2)
        // ==========================================================
        JPanel panelFormAkun = new JPanel(null);

        JLabel lblJudulAkun = new JLabel("Kredensial Akun Siswa (Bagian 2 dari 2)");
        lblJudulAkun.setBounds(30, 25, 400, 25);
        panelFormAkun.add(lblJudulAkun);

        JLabel lblInfoUser = new JLabel("Siswa: -");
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

        JButton btnSimpanFinal = new JButton("Simpan Data Siswa");
        btnSimpanFinal.setBounds(165, 315, 185, 32);
        panelFormAkun.add(btnSimpanFinal);

        mainPanel.add(panelFormData, "FORM_DATA");
        mainPanel.add(panelFormAkun, "FORM_AKUN");
        frame.add(mainPanel);

        // Muat program & data siswa dari PostgreSQL saat form dibuka
        muatDaftarProgram();
        muatDataSiswaDariDb();

        // ==========================================================
        // EVENT / AKSI TOMBOL
        // ==========================================================
        btnDashboard.addActionListener(e -> {
            frame.dispose();
            JframeAdmin.tampilForm("Admin");
        });

        btnNextAkun.addActionListener(e -> {
            String nama = txtNama.getText().trim();
            String nis = txtNis.getText().trim();
            ProgramItem program = (ProgramItem) cmbProgram.getSelectedItem();

            if (nama.isEmpty() || nis.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Nama dan NIS / NISN harus diisi!");
                return;
            }

            try {
                Long.parseLong(nis);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "NIS / NISN harus berupa angka!");
                return;
            }

            if (program == null) {
                JOptionPane.showMessageDialog(frame, "Pilih program terlebih dahulu!");
                return;
            }

            tempNama = nama;
            tempNis = nis;
            tempProgram = program;

            lblInfoUser.setText("Siswa: " + tempNama + " (" + TIPE_USER + " - " + tempProgram.nama + ")");
            txtUsername.setText("");
            txtPassword.setText("");
            txtKonfirmasi.setText("");
            rbAktif.setSelected(true);

            cardLayout.show(mainPanel, "FORM_AKUN");
        });

        btnKembali.addActionListener(e -> cardLayout.show(mainPanel, "FORM_DATA"));

        btnSimpanFinal.addActionListener(e -> {
            String username = txtUsername.getText().trim();
            String password = new String(txtPassword.getPassword());
            String konfirmasi = new String(txtKonfirmasi.getPassword());
            String statusAkun = rbAktif.isSelected() ? "Aktif" : "Non-Aktif";

            if (username.isEmpty() || password.isEmpty() || konfirmasi.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Username, Kata Sandi, dan Konfirmasi Kata Sandi harus diisi!");
                return;
            }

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

            boolean tersimpan = simpanSiswaKeDb(
                tempNama,
                tempNis,
                tempProgram.id,
                username,
                password,
                statusAkun
            );

            if (tersimpan) {
                muatDataSiswaDariDb();
                txtNama.setText("");
                txtNis.setText("");
                if (cmbProgram.getItemCount() > 0) {
                    cmbProgram.setSelectedIndex(0);
                }

                JOptionPane.showMessageDialog(frame, "Data siswa & kredensial akun berhasil disimpan ke database!");
                cardLayout.show(mainPanel, "FORM_DATA");
            }
        });

        btnEdit.addActionListener(e -> {
            int row = tabel.getSelectedRow();
            if (row != -1 && row < rowUserIds.size()) {
                selectedRow = row;
                selectedUserId = rowUserIds.get(row);

                txtNama.setText(model.getValueAt(row, 0).toString());
                txtNis.setText(model.getValueAt(row, 1).toString());
                pilihProgramDiCombo(model.getValueAt(row, 2).toString());

                btnNextAkun.setEnabled(false);
                btnUpdate.setEnabled(true);
                btnDelete.setEnabled(true);
            } else {
                JOptionPane.showMessageDialog(frame, "Pilih baris data yang ingin di-edit terlebih dahulu!");
            }
        });

        btnUpdate.addActionListener(e -> {
            if (selectedRow != -1 && selectedUserId != -1) {
                String nama = txtNama.getText().trim();
                String nis = txtNis.getText().trim();
                ProgramItem program = (ProgramItem) cmbProgram.getSelectedItem();

                if (nama.isEmpty() || nis.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Nama dan NIS / NISN harus diisi!");
                    return;
                }

                try {
                    Long.parseLong(nis);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "NIS / NISN harus berupa angka!");
                    return;
                }

                if (program == null) {
                    JOptionPane.showMessageDialog(frame, "Pilih program terlebih dahulu!");
                    return;
                }

                boolean terupdate = updateSiswaDiDb(selectedUserId, nama, nis, program.id);
                if (terupdate) {
                    muatDataSiswaDariDb();
                    txtNama.setText("");
                    txtNis.setText("");
                    if (cmbProgram.getItemCount() > 0) {
                        cmbProgram.setSelectedIndex(0);
                    }
                    btnNextAkun.setEnabled(true);
                    btnUpdate.setEnabled(false);
                    btnDelete.setEnabled(false);
                    selectedRow = -1;
                    selectedUserId = -1;

                    JOptionPane.showMessageDialog(frame, "Data siswa berhasil diperbarui di database!");
                }
            }
        });

        btnDelete.addActionListener(e -> {
            int row = tabel.getSelectedRow();
            if (row != -1 && row < rowUserIds.size()) {
                int userId = rowUserIds.get(row);
                boolean terhapus = hapusSiswaDiDb(userId);
                if (terhapus) {
                    muatDataSiswaDariDb();
                    txtNama.setText("");
                    txtNis.setText("");
                    if (cmbProgram.getItemCount() > 0) {
                        cmbProgram.setSelectedIndex(0);
                    }
                    btnNextAkun.setEnabled(true);
                    btnUpdate.setEnabled(false);
                    btnDelete.setEnabled(false);
                    selectedRow = -1;
                    selectedUserId = -1;

                    JOptionPane.showMessageDialog(frame, "Data siswa berhasil dihapus dari database!");
                }
            } else {
                JOptionPane.showMessageDialog(frame, "Pilih baris yang ingin dihapus!");
            }
        });

        btnView.addActionListener(e -> {
            int row = tabel.getSelectedRow();
            if (row != -1) {
                String nama = model.getValueAt(row, 0).toString();
                String nis = model.getValueAt(row, 1).toString();
                String program = model.getValueAt(row, 2).toString();
                String username = model.getValueAt(row, 3).toString();
                String statusAkun = model.getValueAt(row, 4).toString();

                JOptionPane.showMessageDialog(
                        frame,
                        "--- Detail Siswa SI-IN ---\n" +
                                "Tipe User   : " + TIPE_USER + "\n" +
                                "Nama        : " + nama + "\n" +
                                "NIS / NISN  : " + nis + "\n" +
                                "Program     : " + program + "\n" +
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