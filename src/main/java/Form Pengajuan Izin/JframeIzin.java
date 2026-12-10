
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
import javax.swing.table.DefaultTableModel;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.BorderLayout;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class JframeIzin {

    public static void tampilForm(
        String nis, String nama, String kelas
    ) {

        JFrame frame = new JFrame();
        frame.setTitle("Form Pengajuan Izin Siswa");
        frame.setSize(750, 650);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.getContentPane().setBackground(
            new Color(240, 240, 240)
        );

        JLabel judul = new JLabel("FORM PENGAJUAN IZIN SISWA");
        judul.setBounds(220, 15, 350, 30);
        judul.setFont(new Font("Arial", Font.BOLD, 18));
        frame.add(judul);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(30, 60, 675, 300);
        panel.setBackground(Color.WHITE);
        frame.add(panel);

        // NIS otomatis
        JLabel lblNIS = new JLabel("NIS");
        lblNIS.setBounds(20, 20, 100, 25);
        panel.add(lblNIS);

        JTextField txtNIS = new JTextField(nis);
        txtNIS.setBounds(150, 20, 200, 25);
        txtNIS.setEditable(false);
        panel.add(txtNIS);

        // Nama otomatis
        JLabel lblNama = new JLabel("Nama Siswa");
        lblNama.setBounds(20, 55, 100, 25);
        panel.add(lblNama);

        JTextField txtNama = new JTextField(nama);
        txtNama.setBounds(150, 55, 200, 25);
        txtNama.setEditable(false);
        panel.add(txtNama);

        // Kelas otomatis
        JLabel lblKelas = new JLabel("Kelas");
        lblKelas.setBounds(20, 90, 100, 25);
        panel.add(lblKelas);

        JTextField txtKelas = new JTextField(kelas);
        txtKelas.setBounds(150, 90, 200, 25);
        txtKelas.setEditable(false);
        panel.add(txtKelas);

        // Jenis izin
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

        // Tanggal izin
        JLabel lblTanggal = new JLabel("Tanggal Izin");
        lblTanggal.setBounds(20, 160, 100, 25);
        panel.add(lblTanggal);

        JTextField txtTanggal = new JTextField();
        txtTanggal.setBounds(150, 160, 165, 25);
        txtTanggal.setEditable(false);
        panel.add(txtTanggal);

        JButton btnKalender = new JButton("...");
        btnKalender.setBounds(320, 160, 30, 25);
        panel.add(btnKalender);

        // Alasan izin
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

        // Tombol
        JButton btnKirim = new JButton("Kirim");
        btnKirim.setBounds(150, 265, 90, 25);
        panel.add(btnKirim);

        JButton btnReset = new JButton("Reset");
        btnReset.setBounds(250, 265, 90, 25);
        panel.add(btnReset);

        // Tabel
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

        JScrollPane scrollTabel =
            new JScrollPane(tabel);

        scrollTabel.setBounds(30, 380, 675, 170);
        frame.add(scrollTabel);

        // Tombol buka kalender
        btnKalender.addActionListener(e -> {
            tampilKalender(frame, txtTanggal);
        });

        // Proses kirim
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

        // Proses reset
        btnReset.addActionListener(e -> {

            cbJenis.setSelectedIndex(0);
            txtTanggal.setText("");
            txtAlasan.setText("");

        });

        frame.setVisible(true);
    }

    // Membuat kalender sendiri
    public static void tampilKalender(
        JFrame frame, JTextField txtTanggal
    ) {

        JDialog kalender = new JDialog(
            frame, "Pilih Tanggal", true
        );

        kalender.setSize(320, 300);
        kalender.setLocationRelativeTo(frame);
        kalender.setLayout(new BorderLayout());

        Calendar cal = Calendar.getInstance();

        JLabel lblBulan = new JLabel(
            "", SwingConstants.CENTER
        );

        lblBulan.setFont(
            new Font("Arial", Font.BOLD, 16)
        );

        JButton btnSebelumnya =
            new JButton("<");

        JButton btnBerikutnya =
            new JButton(">");

        JPanel panelAtas = new JPanel(
            new BorderLayout()
        );

        panelAtas.add(btnSebelumnya, BorderLayout.WEST);
        panelAtas.add(lblBulan, BorderLayout.CENTER);
        panelAtas.add(btnBerikutnya, BorderLayout.EAST);

        kalender.add(panelAtas, BorderLayout.NORTH);

        JPanel panelTanggal = new JPanel(
            new GridLayout(7, 7, 3, 3)
        );

        kalender.add(
            panelTanggal, BorderLayout.CENTER
        );

        String[] hari = {
            "Min", "Sen", "Sel", "Rab",
            "Kam", "Jum", "Sab"
        };

        SimpleDateFormat formatBulan =
            new SimpleDateFormat("MMMM yyyy");

        Runnable tampilkan = () -> {

            lblBulan.setText(
                formatBulan.format(cal.getTime())
            );

            panelTanggal.removeAll();

            for (String h : hari) {
                JLabel label = new JLabel(
                    h, SwingConstants.CENTER
                );

                label.setFont(
                    new Font("Arial", Font.BOLD, 12)
                );

                panelTanggal.add(label);
            }

            Calendar awal = (Calendar) cal.clone();
            awal.set(Calendar.DAY_OF_MONTH, 1);

            int hariPertama =
                awal.get(Calendar.DAY_OF_WEEK) - 1;

            int jumlahHari =
                cal.getActualMaximum(
                    Calendar.DAY_OF_MONTH
                );

            for (int i = 0; i < hariPertama; i++) {
                panelTanggal.add(new JLabel(""));
            }

            for (int i = 1; i <= jumlahHari; i++) {

                final int tanggal = i;

                JButton tombol = new JButton(
                    String.valueOf(i)
                );

                tombol.setMargin(
                    new java.awt.Insets(1, 1, 1, 1)
                );

                tombol.addActionListener(e -> {

                    Calendar pilihan =
                        (Calendar) cal.clone();

                    pilihan.set(
                        Calendar.DAY_OF_MONTH,
                        tanggal
                    );

                    SimpleDateFormat formatTanggal =
                        new SimpleDateFormat("dd-MM-yyyy");

                    txtTanggal.setText(
                        formatTanggal.format(
                            pilihan.getTime()
                        )
                    );

                    kalender.dispose();
                });

                panelTanggal.add(tombol);
            }

            panelTanggal.revalidate();
            panelTanggal.repaint();
        };

        btnSebelumnya.addActionListener(e -> {
            cal.add(Calendar.MONTH, -1);
            tampilkan.run();
        });

        btnBerikutnya.addActionListener(e -> {
            cal.add(Calendar.MONTH, 1);
            tampilkan.run();
        });

        tampilkan.run();

        kalender.setVisible(true);
    }
}
