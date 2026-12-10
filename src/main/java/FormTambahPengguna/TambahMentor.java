package FormTambahPengguna;

import Backend.DBHelper;
import FormLogin.JframeAdmin;
import java.awt.CardLayout;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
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

public class TambahMentor {
    private static final String TIPE_USER = "Mentor";

    private static DefaultTableModel model;
    private static JTable tabel;

    // Memetakan nama_program -> id di tabel program
    private static final Map<String, Integer> mapProgramId = new LinkedHashMap<>();
    private static final List<JCheckBox> daftarProgramCb = new ArrayList<>();

    // Menyimpan id user (mentor_id) per baris tabel agar mudah dipakai saat Update / Hapus
    private static final List<Integer> rowUserIds = new ArrayList<>();
    private static int selectedRow = -1;
    private static int selectedUserId = -1;

    // Menyimpan data sementara saat pindah dari Halaman 1 ke Halaman 2
    private static String tempNama;
    private static String tempNip;
    private static List<Integer> tempProgramIds;
    private static String tempProgramTeks;

    private static void muatCheckboxProgramDariDb(JPanel panelFormData) {
        mapProgramId.clear();
        for (JCheckBox cb : daftarProgramCb) {
            panelFormData.remove(cb);
        }
        daftarProgramCb.clear();

        String sql = "SELECT id, nama_program FROM program ORDER BY id ASC";

        try (
            Connection c = DBHelper.getConnection();
            PreparedStatement ps = c.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {
            int idx = 0;
            while (rs.next()) {
                int id = rs.getInt("id");
                String namaProgram = rs.getString("nama_program");
                if (namaProgram == null || namaProgram.trim().isEmpty()) {
                    continue;
                }
                namaProgram = namaProgram.trim();
                mapProgramId.put(namaProgram, id);

                JCheckBox cb = new JCheckBox(namaProgram);
                int col = idx % 2;
                int row = idx / 2;
                int x = (col == 0) ? 165 : 355;
                int y = 95 + (row * 26);
                cb.setBounds(x, y, 185, 24);
                panelFormData.add(cb);
                daftarProgramCb.add(cb);
                idx++;
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Gagal memuat daftar program: " + ex.getMessage());
        }

        panelFormData.revalidate();
        panelFormData.repaint();
    }

    private static List<Integer> ambilProgramIdsTerpilih() {
        List<Integer> ids = new ArrayList<>();
        for (JCheckBox cb : daftarProgramCb) {
            if (cb.isSelected()) {
                Integer id = mapProgramId.get(cb.getText());
                if (id != null && !ids.contains(id)) {
                    ids.add(id);
                }
            }
        }
        return ids;
    }

    private static String ambilProgramTeksTerpilih() {
        List<String> terpilih = new ArrayList<>();
        for (JCheckBox cb : daftarProgramCb) {
            if (cb.isSelected()) {
                terpilih.add(cb.getText());
            }
        }
        return String.join(", ", terpilih);
    }

    private static void setProgramTerpilih(String programGabungan) {
        Set<String> daftar = new LinkedHashSet<>();
        if (programGabungan != null && !programGabungan.trim().isEmpty()) {
            for (String item : programGabungan.split(",")) {
                String bersih = item.trim();
                if (!bersih.isEmpty()) {
                    daftar.add(bersih);
                }
            }
        }
        for (JCheckBox cb : daftarProgramCb) {
            cb.setSelected(daftar.contains(cb.getText()));
        }
    }

    private static void muatDataMentorDariDb() {
        model.setRowCount(0);
        rowUserIds.clear();

        // Menggabungkan banyak program per mentor jika muncul lebih dari satu baris di view_data_mentor
        Map<Integer, String[]> barisMentor = new LinkedHashMap<>();
        Map<Integer, Set<String>> programPerMentor = new LinkedHashMap<>();

        String sql =
            "SELECT id, nama, nip, nama_program, username, status_akun " +
            "FROM view_data_mentor " +
            "ORDER BY id ASC, tanggal_penugasan ASC NULLS LAST";

        try (
            Connection c = DBHelper.getConnection();
            PreparedStatement ps = c.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {
            while (rs.next()) {
                int id = rs.getInt("id");
                String nama = rs.getString("nama");
                String nip = rs.getString("nip");
                String namaProgram = rs.getString("nama_program");
                String username = rs.getString("username");
                String statusAkun = rs.getString("status_akun");

                if (!barisMentor.containsKey(id)) {
                    barisMentor.put(id, new String[] {
                        nama != null ? nama : "",
                        nip != null ? nip : "",
                        "",
                        username != null ? username : "",
                        statusAkun != null ? statusAkun : "aktif"
                    });
                    programPerMentor.put(id, new LinkedHashSet<>());
                }

                if (namaProgram != null && !namaProgram.trim().isEmpty()) {
                    programPerMentor.get(id).add(namaProgram.trim());
                }
            }

            for (Map.Entry<Integer, String[]> entry : barisMentor.entrySet()) {
                int id = entry.getKey();
                String[] data = entry.getValue();
                Set<String> setProg = programPerMentor.get(id);
                data[2] = (setProg != null && !setProg.isEmpty())
                    ? String.join(", ", setProg)
                    : "-";

                rowUserIds.add(id);
                model.addRow(data);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Gagal memuat data mentor dari database: " + ex.getMessage());
        }
    }

    private static boolean simpanMentorKeDb(
            String nama,
            String nip,
            List<Integer> programIds,
            String username,
            String password,
            String statusAkun
    ) {
        String emailDefault = username + "@mentor.siin.local";
        String statusDb = statusAkun.toLowerCase();

        String insertUserSql =
            "INSERT INTO users (nama, username, email, password, role, nip, status_akun) " +
            "VALUES (?, ?, ?, crypt(?, gen_salt('bf')), 'mentor', ?, ?) " +
            "RETURNING id";

        String insertRelasiSql =
            "INSERT INTO mentor_program (mentor_id, program_id) VALUES (?, ?)";

        try (Connection c = DBHelper.getConnection()) {
            c.setAutoCommit(false);

            int userId = -1;
            try (PreparedStatement psUser = c.prepareStatement(insertUserSql)) {
                psUser.setString(1, nama);
                psUser.setString(2, username);
                psUser.setString(3, emailDefault);
                psUser.setString(4, password);
                psUser.setString(5, nip);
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
                for (Integer programId : programIds) {
                    psRelasi.setInt(1, userId);
                    psRelasi.setInt(2, programId);
                    psRelasi.addBatch();
                }
                psRelasi.executeBatch();
            }

            c.commit();
            return true;
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Gagal menyimpan data mentor ke database: " + ex.getMessage());
            return false;
        }
    }

    private static boolean updateMentorDiDb(int userId, String nama, String nip, List<Integer> programIds) {
        String updateUserSql = "UPDATE users SET nama = ?, nip = ?, updated_at = NOW() WHERE id = ?";
        String deleteRelasiSql = "DELETE FROM mentor_program WHERE mentor_id = ?";
        String insertRelasiSql = "INSERT INTO mentor_program (mentor_id, program_id) VALUES (?, ?)";

        try (Connection c = DBHelper.getConnection()) {
            c.setAutoCommit(false);

            try (PreparedStatement psUser = c.prepareStatement(updateUserSql)) {
                psUser.setString(1, nama);
                psUser.setString(2, nip);
                psUser.setInt(3, userId);
                psUser.executeUpdate();
            }

            try (PreparedStatement psDel = c.prepareStatement(deleteRelasiSql)) {
                psDel.setInt(1, userId);
                psDel.executeUpdate();
            }

            try (PreparedStatement psIns = c.prepareStatement(insertRelasiSql)) {
                for (Integer programId : programIds) {
                    psIns.setInt(1, userId);
                    psIns.setInt(2, programId);
                    psIns.addBatch();
                }
                psIns.executeBatch();
            }

            c.commit();
            return true;
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Gagal memperbarui data mentor: " + ex.getMessage());
            return false;
        }
    }

    private static boolean hapusMentorDiDb(int userId) {
        String deleteRelasiSql = "DELETE FROM mentor_program WHERE mentor_id = ?";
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
            JOptionPane.showMessageDialog(null, "Gagal menghapus data mentor: " + ex.getMessage());
            return false;
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame();
        frame.setSize(820, 565);
        frame.setTitle("SI-IN : Kelola Data Mentor");
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        CardLayout cardLayout = new CardLayout();
        JPanel mainPanel = new JPanel(cardLayout);

        // ==========================================================
        // HALAMAN 1: FORM DATA MENTOR & TABEL CRUD
        // ==========================================================
        JPanel panelFormData = new JPanel(null);

        JButton btnDashboard = new JButton("← Dashboard");
        btnDashboard.setBounds(655, 20, 125, 30);
        panelFormData.add(btnDashboard);

        JLabel lblNama = new JLabel("Nama Lengkap");
        lblNama.setBounds(30, 25, 125, 25);
        panelFormData.add(lblNama);

        JTextField txtNama = new JTextField();
        txtNama.setBounds(165, 25, 320, 25);
        panelFormData.add(txtNama);

        JLabel lblNip = new JLabel("NIP");
        lblNip.setBounds(30, 60, 125, 25);
        panelFormData.add(lblNip);

        JTextField txtNip = new JTextField();
        txtNip.setBounds(165, 60, 320, 25);
        panelFormData.add(txtNip);

        JLabel lblProgram = new JLabel("Program");
        lblProgram.setBounds(30, 95, 125, 25);
        panelFormData.add(lblProgram);

        // Tombol CRUD
        JButton btnNextAkun = new JButton("Lanjut ke Akun →");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Hapus");
        JButton btnEdit = new JButton("Edit");
        JButton btnView = new JButton("Detail");

        btnUpdate.setEnabled(false);
        btnDelete.setEnabled(false);

        btnNextAkun.setBounds(30, 162, 155, 30);
        btnUpdate.setBounds(195, 162, 100, 30);
        btnDelete.setBounds(305, 162, 100, 30);

        panelFormData.add(btnNextAkun);
        panelFormData.add(btnUpdate);
        panelFormData.add(btnDelete);

        String[] kolom = {
            "Nama Lengkap", "NIP", "Program",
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
        columnModel.getColumn(1).setPreferredWidth(140); // NIP
        columnModel.getColumn(2).setPreferredWidth(250); // Program (bisa lebih dari 1)
        columnModel.getColumn(3).setPreferredWidth(140); // Username
        columnModel.getColumn(4).setPreferredWidth(110); // Status Akun

        JScrollPane scrollPane = new JScrollPane(
                tabel,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED
        );
        scrollPane.setBounds(30, 210, 635, 285);
        panelFormData.add(scrollPane);

        btnEdit.setBounds(680, 210, 100, 30);
        btnView.setBounds(680, 250, 100, 30);
        panelFormData.add(btnEdit);
        panelFormData.add(btnView);

        // ==========================================================
        // HALAMAN 2: KREDENSIAL AKUN MENTOR (BAGIAN 2 DARI 2)
        // ==========================================================
        JPanel panelFormAkun = new JPanel(null);

        JLabel lblJudulAkun = new JLabel("Kredensial Akun Mentor (Bagian 2 dari 2)");
        lblJudulAkun.setBounds(30, 25, 400, 25);
        panelFormAkun.add(lblJudulAkun);

        JLabel lblInfoUser = new JLabel("Mentor: -");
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

        JButton btnSimpanFinal = new JButton("Simpan Data Mentor");
        btnSimpanFinal.setBounds(165, 315, 185, 32);
        panelFormAkun.add(btnSimpanFinal);

        mainPanel.add(panelFormData, "FORM_DATA");
        mainPanel.add(panelFormAkun, "FORM_AKUN");
        frame.add(mainPanel);

        // Muat daftar program & data mentor dari PostgreSQL saat form dibuka
        muatCheckboxProgramDariDb(panelFormData);
        muatDataMentorDariDb();

        // ==========================================================
        // EVENT / AKSI TOMBOL
        // ==========================================================
        btnDashboard.addActionListener(e -> {
            frame.dispose();
            JframeAdmin.tampilForm("Admin");
        });

        btnNextAkun.addActionListener(e -> {
            String nama = txtNama.getText().trim();
            String nip = txtNip.getText().trim();
            List<Integer> programIds = ambilProgramIdsTerpilih();
            String programTeks = ambilProgramTeksTerpilih();

            if (nama.isEmpty() || nip.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Nama dan NIP harus diisi!");
                return;
            }

            try {
                Long.parseLong(nip);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "NIP harus berupa angka!");
                return;
            }

            if (programIds.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Pilih minimal 1 program untuk mentor!");
                return;
            }

            tempNama = nama;
            tempNip = nip;
            tempProgramIds = programIds;
            tempProgramTeks = programTeks;

            lblInfoUser.setText("Mentor: " + tempNama + " (" + TIPE_USER + " - " + tempProgramTeks + ")");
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

            boolean tersimpan = simpanMentorKeDb(
                tempNama,
                tempNip,
                tempProgramIds,
                username,
                password,
                statusAkun
            );

            if (tersimpan) {
                muatDataMentorDariDb();
                txtNama.setText("");
                txtNip.setText("");
                setProgramTerpilih("");

                JOptionPane.showMessageDialog(frame, "Data mentor & kredensial akun berhasil disimpan ke database!");
                cardLayout.show(mainPanel, "FORM_DATA");
            }
        });

        btnEdit.addActionListener(e -> {
            int row = tabel.getSelectedRow();
            if (row != -1 && row < rowUserIds.size()) {
                selectedRow = row;
                selectedUserId = rowUserIds.get(row);

                txtNama.setText(model.getValueAt(row, 0).toString());
                txtNip.setText(model.getValueAt(row, 1).toString());
                setProgramTerpilih(model.getValueAt(row, 2).toString());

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
                String nip = txtNip.getText().trim();
                List<Integer> programIds = ambilProgramIdsTerpilih();

                if (nama.isEmpty() || nip.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Nama dan NIP harus diisi!");
                    return;
                }

                try {
                    Long.parseLong(nip);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "NIP harus berupa angka!");
                    return;
                }

                if (programIds.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Pilih minimal 1 program untuk mentor!");
                    return;
                }

                boolean terupdate = updateMentorDiDb(selectedUserId, nama, nip, programIds);
                if (terupdate) {
                    muatDataMentorDariDb();
                    txtNama.setText("");
                    txtNip.setText("");
                    setProgramTerpilih("");
                    btnNextAkun.setEnabled(true);
                    btnUpdate.setEnabled(false);
                    btnDelete.setEnabled(false);
                    selectedRow = -1;
                    selectedUserId = -1;

                    JOptionPane.showMessageDialog(frame, "Data mentor berhasil diperbarui di database!");
                }
            }
        });

        btnDelete.addActionListener(e -> {
            int row = tabel.getSelectedRow();
            if (row != -1 && row < rowUserIds.size()) {
                int userId = rowUserIds.get(row);
                boolean terhapus = hapusMentorDiDb(userId);
                if (terhapus) {
                    muatDataMentorDariDb();
                    txtNama.setText("");
                    txtNip.setText("");
                    setProgramTerpilih("");
                    btnNextAkun.setEnabled(true);
                    btnUpdate.setEnabled(false);
                    btnDelete.setEnabled(false);
                    selectedRow = -1;
                    selectedUserId = -1;

                    JOptionPane.showMessageDialog(frame, "Data mentor berhasil dihapus dari database!");
                }
            } else {
                JOptionPane.showMessageDialog(frame, "Pilih baris yang ingin dihapus!");
            }
        });

        btnView.addActionListener(e -> {
            int row = tabel.getSelectedRow();
            if (row != -1) {
                String nama = model.getValueAt(row, 0).toString();
                String nip = model.getValueAt(row, 1).toString();
                String program = model.getValueAt(row, 2).toString();
                String username = model.getValueAt(row, 3).toString();
                String statusAkun = model.getValueAt(row, 4).toString();

                JOptionPane.showMessageDialog(
                        frame,
                        "--- Detail Mentor SI-IN ---\n" +
                                "Tipe User   : " + TIPE_USER + "\n" +
                                "Nama        : " + nama + "\n" +
                                "NIP         : " + nip + "\n" +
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