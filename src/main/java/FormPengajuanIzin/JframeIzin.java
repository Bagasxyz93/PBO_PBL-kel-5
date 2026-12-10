

package FormPengajuanIzin;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JScrollPane;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JDialog;
import javax.swing.SwingConstants;
import javax.swing.BorderFactory;
import javax.swing.table.DefaultTableModel;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Insets;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class JframeIzin {

    static Color biru = new Color(38, 83, 140);
    static Color biruMuda = new Color(225, 238, 252);
    static Color abu = new Color(245, 247, 250);
    static Color putih = Color.WHITE;
    static Color hitam = new Color(45, 45, 45);

    public static void tampilForm(
        String nis, String nama, String kelas
    ) {

        JFrame frame = new JFrame();
        frame.setTitle("Form Pengajuan Izin Siswa");
        frame.setSize(750, 650);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.getContentPane().setBackground(abu);

        JLabel judul = new JLabel("FORM PENGAJUAN IZIN SISWA");
        judul.setBounds(30, 15, 500, 30);
        judul.setFont(new Font("Arial", Font.BOLD, 20));
        judul.setForeground(biru);
        frame.add(judul);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(30, 60, 675, 300);
        panel.setBackground(putih);
        panel.setBorder(
            BorderFactory.createLineBorder(
                new Color(220, 225, 230)
            )
        );
        frame.add(panel);

        JLabel lblNIS = new JLabel("NIS");
        lblNIS.setBounds(20, 20, 100, 25);
        panel.add(lblNIS);

        JTextField txtNIS = new JTextField(nis);
        txtNIS.setBounds(150, 20, 200, 25);
        txtNIS.setEditable(false);
        panel.add(txtNIS);

        JLabel lblNama = new JLabel("Nama Siswa");
        lblNama.setBounds(20, 55, 100, 25);
        panel.add(lblNama);

        JTextField txtNama = new JTextField(nama);
        txtNama.setBounds(150, 55, 200, 25);
        txtNama.setEditable(false);
        panel.add(txtNama);

        JLabel lblKelas = new JLabel("Kelas");
        lblKelas.setBounds(20, 90, 100, 25);
        panel.add(lblKelas);

        JTextField txtKelas = new JTextField(kelas);
        txtKelas.setBounds(150, 90, 200, 25);
        txtKelas.setEditable(false);
        panel.add(txtKelas);

        JLabel lblJenis = new JLabel("Jenis Izin");
        lblJenis.setBounds(20, 125, 100, 25);
        panel.add(lblJenis);

        String[] jenisIzin = {
            "Pilih Jenis Izin",
            "Sakit",
            "Keperluan Keluarga",
            "Lainnya"
        };

        JComboBox<String> cbJenis =
            new JComboBox<>(jenisIzin);

        cbJenis.setBounds(150, 125, 200, 25);
        panel.add(cbJenis);

        JLabel lblTanggal = new JLabel("Tanggal Izin");
        lblTanggal.setBounds(20, 160, 100, 25);
        panel.add(lblTanggal);

        JTextField txtTanggal = new JTextField();
        txtTanggal.setBounds(150, 160, 165, 25);
        txtTanggal.setEditable(false);
        txtTanggal.setBackground(putih);
        panel.add(txtTanggal);

        JButton btnKalender = new JButton("Pilih");
        btnKalender.setBounds(320, 160, 65, 25);
        btnKalender.setBackground(biru);
        btnKalender.setForeground(putih);
        btnKalender.setFocusPainted(false);
        panel.add(btnKalender);

        JLabel lblAlasan = new JLabel("Alasan Izin");
        lblAlasan.setBounds(20, 195, 100, 25);
        panel.add(lblAlasan);

        JTextArea txtAlasan = new JTextArea();
        txtAlasan.setLineWrap(true);
        txtAlasan.setWrapStyleWord(true);

        JScrollPane scrollAlasan =
            new JScrollPane(txtAlasan);

        scrollAlasan.setBounds(150, 195, 300, 60);
        panel.add(scrollAlasan);

        JButton btnKirim = new JButton("Kirim");
        btnKirim.setBounds(150, 265, 90, 25);
        btnKirim.setBackground(biru);
        btnKirim.setForeground(putih);
        btnKirim.setFocusPainted(false);
        panel.add(btnKirim);

        JButton btnReset = new JButton("Reset");
        btnReset.setBounds(250, 265, 90, 25);
        btnReset.setFocusPainted(false);
        panel.add(btnReset);

        String[] kolom = {
            "NIS", "Nama", "Kelas",
            "Jenis Izin", "Tanggal", "Alasan"
        };

        DefaultTableModel model =
            new DefaultTableModel(kolom, 0) {

            @Override
            public boolean isCellEditable(
                int row, int column
            ) {
                return false;
            }
        };

        JTable tabel = new JTable(model);
        tabel.setRowHeight(25);
        tabel.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 12)
        );

        JScrollPane scrollTabel =
            new JScrollPane(tabel);

        scrollTabel.setBounds(30, 380, 675, 170);
        frame.add(scrollTabel);

        btnKalender.addActionListener(e -> {
            tampilKalender(frame, txtTanggal);
        });

        btnKirim.addActionListener(e -> {

            String jenis =
                cbJenis.getSelectedItem().toString();

            String tanggal =
                txtTanggal.getText().trim();

            String alasan =
                txtAlasan.getText().trim();

            if (cbJenis.getSelectedIndex() == 0
                || tanggal.isEmpty()
                || alasan.isEmpty()) {

                JOptionPane.showMessageDialog(
                    frame,
                    "Semua data harus diisi!"
                );

                return;
            }

            model.addRow(new Object[] {
                nis,
                nama,
                kelas,
                jenis,
                tanggal,
                alasan
            });

            JOptionPane.showMessageDialog(
                frame,
                "Pengajuan izin berhasil ditambahkan!"
            );

            cbJenis.setSelectedIndex(0);
            txtTanggal.setText("");
            txtAlasan.setText("");
        });

        btnReset.addActionListener(e -> {
            cbJenis.setSelectedIndex(0);
            txtTanggal.setText("");
            txtAlasan.setText("");
        });

        frame.setVisible(true);
    }

    // Kalender
    public static void tampilKalender(
        JFrame frame, JTextField txtTanggal
    ) {

        JDialog kalender = new JDialog(
            frame, "Pilih Tanggal", true
        );

        kalender.setSize(390, 430);
        kalender.setResizable(false);
        kalender.setLocationRelativeTo(frame);
        kalender.setLayout(new BorderLayout(10, 10));
        kalender.getContentPane().setBackground(putih);

        Calendar cal = Calendar.getInstance();
        Calendar hariIni = Calendar.getInstance();

        Locale indonesia = new Locale("id", "ID");

        SimpleDateFormat formatBulan =
            new SimpleDateFormat("MMMM yyyy", indonesia);

        SimpleDateFormat formatTanggal =
            new SimpleDateFormat("dd-MM-yyyy");

        // Bagian atas kalender
        JPanel panelAtas = new JPanel(new BorderLayout());
        panelAtas.setBackground(putih);
        panelAtas.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 10, 15)
        );

        JButton btnSebelumnya = new JButton("<");
        JButton btnBerikutnya = new JButton(">");

        JLabel lblBulan = new JLabel(
            "", SwingConstants.CENTER
        );

        lblBulan.setFont(
            new Font("Arial", Font.BOLD, 20)
        );
        lblBulan.setForeground(biru);

        btnSebelumnya.setFocusPainted(false);
        btnBerikutnya.setFocusPainted(false);

        btnSebelumnya.setBackground(biruMuda);
        btnBerikutnya.setBackground(biruMuda);

        panelAtas.add(btnSebelumnya, BorderLayout.WEST);
        panelAtas.add(lblBulan, BorderLayout.CENTER);
        panelAtas.add(btnBerikutnya, BorderLayout.EAST);

        kalender.add(panelAtas, BorderLayout.NORTH);

        // Bagian tanggal
        JPanel panelTanggal = new JPanel(
            new GridLayout(7, 7, 5, 5)
        );

        panelTanggal.setBackground(putih);
        panelTanggal.setBorder(
            BorderFactory.createEmptyBorder(5, 15, 5, 15)
        );

        kalender.add(panelTanggal, BorderLayout.CENTER);

        String[] hari = {
            "Sen", "Sel", "Rab", "Kam",
            "Jum", "Sab", "Min"
        };

        Runnable tampilkan = () -> {

            String namaBulan =
                formatBulan.format(cal.getTime());

            lblBulan.setText(
                namaBulan.substring(0, 1).toUpperCase()
                + namaBulan.substring(1)
            );

            panelTanggal.removeAll();

            // Nama hari
            for (String h : hari) {

                JLabel label = new JLabel(
                    h, SwingConstants.CENTER
                );

                label.setFont(
                    new Font("Arial", Font.BOLD, 12)
                );

                label.setForeground(biru);

                panelTanggal.add(label);
            }

            Calendar awal = (Calendar) cal.clone();
            awal.set(Calendar.DAY_OF_MONTH, 1);

            int hariPertama =
                awal.get(Calendar.DAY_OF_WEEK);

            // Mengubah urutan agar dimulai dari Senin
            int posisiAwal =
                (hariPertama - Calendar.MONDAY + 7) % 7;

            int jumlahHari =
                cal.getActualMaximum(
                    Calendar.DAY_OF_MONTH
                );

            // Mengisi tanggal kosong sebelum tanggal 1
            for (int i = 0; i < posisiAwal; i++) {
                panelTanggal.add(new JLabel(""));
            }

            // Membuat tombol tanggal
            for (int i = 1; i <= jumlahHari; i++) {

                final int tanggal = i;

                JButton tombol = new JButton(
                    String.valueOf(tanggal)
                );

                tombol.setFont(
                    new Font("Arial", Font.PLAIN, 13)
                );

                tombol.setMargin(
                    new Insets(2, 2, 2, 2)
                );

                tombol.setFocusPainted(false);
                tombol.setBorderPainted(false);
                tombol.setOpaque(true);
                tombol.setBackground(putih);
                tombol.setForeground(hitam);

                Calendar tanggalIni =
                    (Calendar) cal.clone();

                tanggalIni.set(Calendar.DAY_OF_MONTH, tanggal);

                // Menandai tanggal hari ini
                if (tanggalIni.get(Calendar.YEAR)
                    == hariIni.get(Calendar.YEAR)
                    && tanggalIni.get(Calendar.DAY_OF_YEAR)
                    == hariIni.get(Calendar.DAY_OF_YEAR)) {

                    tombol.setBackground(biruMuda);
                    tombol.setForeground(biru);
                    tombol.setFont(
                        new Font("Arial", Font.BOLD, 13)
                    );
                }

                tombol.addActionListener(e -> {

                    Calendar pilihan =
                        (Calendar) cal.clone();

                    pilihan.set(
                        Calendar.DAY_OF_MONTH,
                        tanggal
                    );

                    txtTanggal.setText(
                        formatTanggal.format(
                            pilihan.getTime()
                        )
                    );

                    kalender.dispose();
                });

                panelTanggal.add(tombol);
            }

            // Mengisi sisa kotak sampai 42 tanggal
            int jumlahKotak =
                42 - posisiAwal - jumlahHari;

            for (int i = 0; i < jumlahKotak; i++) {
                panelTanggal.add(new JLabel(""));
            }

            panelTanggal.revalidate();
            panelTanggal.repaint();
        };

        // Navigasi bulan
        btnSebelumnya.addActionListener(e -> {
            cal.add(Calendar.MONTH, -1);
            tampilkan.run();
        });

        btnBerikutnya.addActionListener(e -> {
            cal.add(Calendar.MONTH, 1);
            tampilkan.run();
        });

        // Bagian bawah kalender
        JPanel panelBawah = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 10, 10)
        );

        panelBawah.setBackground(putih);
        panelBawah.setBorder(
            BorderFactory.createEmptyBorder(0, 10, 5, 10)
        );

        JButton btnHariIni = new JButton("Hari Ini");
        JButton btnBatal = new JButton("Batal");

        btnHariIni.setBackground(biru);
        btnHariIni.setForeground(putih);
        btnHariIni.setFocusPainted(false);

        btnBatal.setFocusPainted(false);

        panelBawah.add(btnHariIni);
        panelBawah.add(btnBatal);

        kalender.add(panelBawah, BorderLayout.SOUTH);

        btnHariIni.addActionListener(e -> {
            txtTanggal.setText(
                formatTanggal.format(hariIni.getTime())
            );
            kalender.dispose();
        });

        btnBatal.addActionListener(e -> {
            kalender.dispose();
        });

        tampilkan.run();

        kalender.setVisible(true);
    }
}