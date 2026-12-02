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

        // Panel Login
        JPanel panel = new JPanel();
        panel.setBounds(65, 35, 350, 245);
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);
        frame.add(panel);

        // Judul
        JLabel lblJudul = new JLabel("FORM LOGIN");
        lblJudul.setBounds(115, 15, 150, 30);
        lblJudul.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(lblJudul);

        // Label Username
        JLabel lblUsername = new JLabel("Username");
        lblUsername.setBounds(30, 65, 100, 25);
        panel.add(lblUsername);

        // Input Username
        JTextField txtUsername = new JTextField();
        txtUsername.setBounds(120, 65, 190, 25);
        panel.add(txtUsername);

        // Label Password
        JLabel lblPassword = new JLabel("Password");
        lblPassword.setBounds(30, 105, 100, 25);
        panel.add(lblPassword);

        // Input Password
        JPasswordField txtPassword = new JPasswordField();
        txtPassword.setBounds(120, 105, 190, 25);
        panel.add(txtPassword);

        // Checkbox Password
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

        // Tombol Login
        JButton btnLogin = new JButton("Login");
        btnLogin.setBounds(120, 170, 85, 30);
        panel.add(btnLogin);

        // Tombol Reset
        JButton btnReset = new JButton("Reset");
        btnReset.setBounds(220, 170, 90, 30);
        panel.add(btnReset);

        // Akun Terdaftar
        String[] username = {
            "admin", "siswa", "guru", "rifky"
        };

        String[] password = {
            "admin123", "siswa123", "guru123", "12345"
        };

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

            boolean berhasil = false;

            for (int i = 0; i < username.length; i++) {
                if (user.equals(username[i]) &&
                    pass.equals(password[i])) {
                    berhasil = true;
                    break;
                }
            }

            if (berhasil) {

                JOptionPane.showMessageDialog(
                    frame,
                    "Login Berhasil! Selamat Datang " + user
                );

                frame.dispose();
                tampilHalamanUtama(user);

            } else {

                JOptionPane.showMessageDialog(
                    frame,
                    "Username atau Password salah!"
                );

                txtPassword.setText("");
            }
        });

        // Proses Reset
        btnReset.addActionListener(e -> {
            txtUsername.setText("");
            txtPassword.setText("");
            txtUsername.requestFocus();
        });
        frame.setVisible(true);
    }

    // Halaman Utama
    public static void tampilHalamanUtama(String user) {

        JFrame halaman = new JFrame();
        halaman.setSize(500, 300);
        halaman.setTitle("Halaman Utama");
        halaman.setLocationRelativeTo(null);
        halaman.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        halaman.setLayout(null);

        JLabel judul = new JLabel("HALAMAN UTAMA");
        judul.setBounds(150, 40, 250, 30);
        judul.setFont(new Font("Arial", Font.BOLD, 20));
        halaman.add(judul);

        JLabel welcome = new JLabel(
            "Selamat Datang, " + user
        );
        welcome.setBounds(150, 100, 250, 25);
        halaman.add(welcome);

        JButton btnLogout = new JButton("Logout");
        btnLogout.setBounds(180, 160, 100, 30);
        halaman.add(btnLogout);

        btnLogout.addActionListener(e -> {
            halaman.dispose();
            main(null);
        });

        halaman.setVisible(true);
    }
}