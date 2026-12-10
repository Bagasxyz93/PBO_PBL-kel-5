package FormLogin;

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JCheckBox;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Font;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import Backend.DBHelper;

public class JframeSiin {

    public static void main(String[] args) {

        JFrame frame = new JFrame();

        frame.setSize(500, 350);
        frame.setTitle("Form Login");
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.getContentPane().setBackground(
            new Color(240, 240, 240)
        );

        JPanel panel = new JPanel();
        panel.setBounds(65, 35, 350, 245);
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);
        frame.add(panel);

        JLabel lblJudul = new JLabel("FORM LOGIN");
        lblJudul.setBounds(115, 15, 150, 30);
        lblJudul.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(lblJudul);

        JLabel lblUsername = new JLabel("Username");
        lblUsername.setBounds(30, 65, 100, 25);
        panel.add(lblUsername);

        JTextField txtUsername = new JTextField();
        txtUsername.setBounds(120, 65, 190, 25);
        panel.add(txtUsername);

        JLabel lblPassword = new JLabel("Password");
        lblPassword.setBounds(30, 105, 100, 25);
        panel.add(lblPassword);

        JPasswordField txtPassword = new JPasswordField();
        txtPassword.setBounds(120, 105, 190, 25);
        panel.add(txtPassword);

        JCheckBox cbPassword = new JCheckBox(
            "Tampilkan Password"
        );
        cbPassword.setBounds(120, 135, 180, 20);
        cbPassword.setBackground(Color.WHITE);
        panel.add(cbPassword);

        cbPassword.addActionListener(e -> {
            if (cbPassword.isSelected()) {
                txtPassword.setEchoChar((char) 0);
            } else {
                txtPassword.setEchoChar('•');
            }
        });

        JButton btnLogin = new JButton("Login");
        btnLogin.setBounds(120, 170, 85, 30);
        panel.add(btnLogin);

        JButton btnReset = new JButton("Reset");
        btnReset.setBounds(220, 170, 90, 30);
        panel.add(btnReset);

        // Proses Login
        btnLogin.addActionListener(e -> {

            String user = txtUsername.getText().trim();

            String pass = new String(
                txtPassword.getPassword()
            );

            if (user.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(
                    frame,
                    "Username dan Password harus diisi!"
                );
                return;
            }

            String sql =
                "SELECT u.id, u.nama, u.nisn, " +
                "u.role::text AS role, u.status_akun, " +
                "(REPLACE(u.password, '$2y$', '$2a$') = " +
                "crypt(?, REPLACE(u.password, '$2y$', '$2a$'))) " +
                "AS password_cocok, " +
                "v.nama_program " +
                "FROM users u " +
                "LEFT JOIN view_data_peserta v " +
                "ON u.username = v.username " +
                "WHERE u.username = ?";

            try (
                Connection c = DBHelper.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)
            ) {

                ps.setString(1, pass);
                ps.setString(2, user);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        boolean passwordCocok =
                            rs.getBoolean("password_cocok");

                        String status =
                            rs.getString("status_akun");

                        if (!passwordCocok) {
                            JOptionPane.showMessageDialog(
                                frame,
                                "Username atau Password salah!"
                            );

                            txtPassword.setText("");
                            return;
                        }

                        if (!"aktif".equalsIgnoreCase(status)) {
                            JOptionPane.showMessageDialog(
                                frame,
                                "Akun kamu tidak aktif!"
                            );
                            return;
                        }

                        int pesertaId = rs.getInt("id");
                        String nama = rs.getString("nama");
                        String nisn = rs.getString("nisn");
                        String role = rs.getString("role");
                        String program = rs.getString("nama_program");

                        if (role == null) {
                            JOptionPane.showMessageDialog(
                                frame,
                                "Role pengguna tidak ditemukan!"
                            );
                            return;
                        }

                        role = role.trim().toLowerCase();

                        // Tutup form login
                        frame.dispose();

                        // Arahkan ke dashboard sesuai role
                        switch (role) {

                            case "admin":
                                JframeAdmin.tampilForm(nama);
                                break;

                            case "peserta":
                                JframeSiswa.tampilForm(
                                    pesertaId, nisn, nama, program
                                );
                                break;

                            case "mentor":
                                JframeMentor.tampilForm(nama);
                                break;

                            default:
                                JOptionPane.showMessageDialog(
                                    null,
                                    "Role tidak dikenali: " + role
                                );
                                main(null);
                                break;
                        }

                    } else {
                        JOptionPane.showMessageDialog(
                            frame,
                            "Username atau Password salah!"
                        );

                        txtPassword.setText("");
                    }
                }

            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(
                    frame,
                    "Kesalahan Database: " + ex.getMessage()
                );

                ex.printStackTrace();
            }
        });

        // Tombol Reset
        btnReset.addActionListener(e -> {
            txtUsername.setText("");
            txtPassword.setText("");
            txtUsername.requestFocus();
        });

        frame.setVisible(true);
    }
}
