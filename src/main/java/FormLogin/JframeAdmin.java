package FormLogin;

import FormTambahPengguna.TambahMentor;
import FormTambahPengguna.TambahSiswa;
import FormTambahProgram.TambahProgram;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Font;

public class JframeAdmin {

    public static void tampilForm(String nama) {

        JFrame frame = new JFrame("Dashboard Admin");
        frame.setSize(850, 550);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(null);
        frame.getContentPane().setBackground(Color.WHITE);

        Color biru = new Color(25, 45, 80);
        Color putih = Color.WHITE;

        // Sidebar
        JPanel sidebar = new JPanel();
        sidebar.setBounds(0, 0, 210, 550);
        sidebar.setBackground(biru);
        sidebar.setLayout(null);
        frame.add(sidebar);

        JLabel logo = new JLabel("SI-IN");
        logo.setBounds(30, 25, 150, 40);
        logo.setFont(new Font("Arial", Font.BOLD, 28));
        logo.setForeground(putih);
        sidebar.add(logo);

        JLabel keterangan = new JLabel("Sistem Informasi");
        keterangan.setBounds(30, 65, 160, 25);
        keterangan.setFont(new Font("Arial", Font.PLAIN, 13));
        keterangan.setForeground(putih);
        sidebar.add(keterangan);

        JLabel menu = new JLabel("MENU ADMIN");
        menu.setBounds(30, 125, 150, 25);
        menu.setFont(new Font("Arial", Font.BOLD, 12));
        menu.setForeground(new Color(180, 190, 210));
        sidebar.add(menu);

        String[] daftarMenu = {
            "Dashboard",
            "Tambah Program",
            "Tambah Siswa",
            "Tambah Mentor"
        };

        int posisiY = 160;

        for (String namaMenu : daftarMenu) {
            JButton tombol = new JButton(namaMenu);
            tombol.setBounds(20, posisiY, 170, 34);
            tombol.setBackground(biru);
            tombol.setForeground(putih);
            tombol.setFocusPainted(false);
            tombol.setBorderPainted(false);

            // Aksi tombol menu
            if (namaMenu.equals("Tambah Program")) {
                tombol.addActionListener(e -> {
                    frame.dispose();
                    TambahProgram.tampilForm(nama);
                });
            } else if (namaMenu.equals("Tambah Siswa")) {
                tombol.addActionListener(e -> {
                    frame.dispose();
                    TambahSiswa.main(null);
                });
            } else if (namaMenu.equals("Tambah Mentor")) {
                tombol.addActionListener(e -> {
                    frame.dispose();
                    TambahMentor.main(null);
                });
            }

            sidebar.add(tombol);
            posisiY += 42;
        }

        JButton btnLogout = new JButton("Logout");
        btnLogout.setBounds(20, 465, 170, 38);
        btnLogout.setBackground(new Color(180, 55, 55));
        btnLogout.setForeground(putih);
        btnLogout.setFocusPainted(false);
        sidebar.add(btnLogout);

        // Header
        JLabel judul = new JLabel("Dashboard Admin");
        judul.setBounds(245, 30, 400, 40);
        judul.setFont(new Font("Arial", Font.BOLD, 24));
        judul.setForeground(biru);
        frame.add(judul);

        // Sapaan
        JLabel sambutan = new JLabel("Selamat Datang, Admin!");
        sambutan.setBounds(245, 105, 550, 35);
        sambutan.setFont(new Font("Arial", Font.BOLD, 21));
        frame.add(sambutan);

        JLabel teks = new JLabel("Halo, " + nama + ". Selamat bekerja!");
        teks.setBounds(245, 145, 500, 25);
        teks.setFont(new Font("Arial", Font.PLAIN, 14));
        frame.add(teks);

        // Informasi Admin
        JPanel panelInfo = new JPanel();
        panelInfo.setBounds(245, 205, 550, 180);
        panelInfo.setBackground(new Color(240, 243, 248));
        panelInfo.setLayout(null);
        frame.add(panelInfo);

        JLabel infoJudul = new JLabel("Informasi Akun");
        infoJudul.setBounds(20, 15, 250, 30);
        infoJudul.setFont(new Font("Arial", Font.BOLD, 18));
        panelInfo.add(infoJudul);

        JLabel labelNama = new JLabel("Nama: " + nama);
        labelNama.setBounds(20, 55, 500, 25);
        panelInfo.add(labelNama);

        JLabel labelRole = new JLabel("Role: Administrator");
        labelRole.setBounds(20, 90, 500, 25);
        panelInfo.add(labelRole);

        JLabel labelStatus = new JLabel("Status: Login berhasil");
        labelStatus.setBounds(20, 125, 500, 25);
        panelInfo.add(labelStatus);

        // Logout
        btnLogout.addActionListener(e -> {
            frame.dispose();
            JframeSiin.main(null);
        });

        frame.setVisible(true);
    }
}