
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

        // Data akun siswa
        String[] username = {
            "admin", "siswa", "guru", "rifky"
        };

        String[] password = {
            "admin123", "siswa123", "guru123", "12345"
        };

        // Data identitas siswa
        String[] nis = {
            "10000", "10001", "10002", "12345"
        };

        String[] nama = {
            "Administrator", "Siswa", "Guru", "Rifky"
        };

        String[] kelas = {
            "-", "X-1", "-", "TI-1D"
        };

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

                    JOptionPane.showMessageDialog(
                        frame,
                        "Login Berhasil! Selamat Datang " + user
                    );

                    frame.dispose();

                    tampilHalamanUtama(
                        user, nis[i], nama[i], kelas[i]
                    );

                    break;
                }
            }

            if (!berhasil) {
                JOptionPane.showMessageDialog(
                    frame,
                    "Username atau Password salah!"
                );

                txtPassword.setText("");
            }
        });

        btnReset.addActionListener(e -> {
            txtUsername.setText("");
            txtPassword.setText("");
            txtUsername.requestFocus();
        });

        frame.setVisible(true);
    }

    public static void tampilHalamanUtama(
        String user, String nis, String nama, String kelas
    ) {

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
        welcome.setBounds(150, 90, 250, 25);
        halaman.add(welcome);

        JButton btnIzin = new JButton("Ajukan Izin");
        btnIzin.setBounds(110, 150, 130, 30);
        halaman.add(btnIzin);

        JButton btnLogout = new JButton("Logout");
        btnLogout.setBounds(260, 150, 100, 30);
        halaman.add(btnLogout);

        btnIzin.addActionListener(e -> {

            if (kelas.equals("-")) {
                JOptionPane.showMessageDialog(
                    halaman,
                    "Akun ini tidak memiliki data siswa!"
                );
                return;
            }

            halaman.dispose();
            JframeIzin.tampilForm(nis, nama, kelas);
        });

        btnLogout.addActionListener(e -> {
            halaman.dispose();
            main(null);
        });

        halaman.setVisible(true);
    }
}
