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

import javax.swing.table.DefaultTableModel;

import java.awt.Color;
import java.awt.Font;

import java.text.ParseException;
import java.text.SimpleDateFormat;

public class JframeIzin {

    public static void main(String[] args) {

        JFrame frame = new JFrame();
        frame.setTitle("Form Pengajuan Izin Siswa");
        frame.setSize(750, 600);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(240, 240, 240));

        JLabel judul = new JLabel("FORM PENGAJUAN IZIN SISWA");
        judul.setBounds(220, 15, 350, 30);
        judul.setFont(new Font("Arial", Font.BOLD, 18));
        frame.add(judul);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(30, 60, 675, 280);
        panel.setBackground(Color.WHITE);
        frame.add(panel);

        JLabel lblNIS = new JLabel("NIS");
        lblNIS.setBounds(20, 20, 100, 25);
        panel.add(lblNIS);

        JTextField txtNIS = new JTextField();
        txtNIS.setBounds(150, 20, 200, 25);
        panel.add(txtNIS);

        JLabel lblNama = new JLabel("Nama Siswa");
        lblNama.setBounds(20, 55, 100, 25);
        panel.add(lblNama);

        JTextField txtNama = new JTextField();
        txtNama.setBounds(150, 55, 200, 25);
        panel.add(txtNama);

        JLabel lblKelas = new JLabel("Kelas");
        lblKelas.setBounds(20, 90, 100, 25);
        panel.add(lblKelas);

        JTextField txtKelas = new JTextField();
        txtKelas.setBounds(150, 90, 200, 25);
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

        JComboBox<String> cbJenis = new JComboBox<>(jenisIzin);
        cbJenis.setBounds(150, 125, 200, 25);
        panel.add(cbJenis);

        JLabel lblTanggal = new JLabel("Tanggal Izin");
        lblTanggal.setBounds(20, 160, 100, 25);
        panel.add(lblTanggal);

        JTextField txtTanggal = new JTextField();
        txtTanggal.setBounds(150, 160, 200, 25);
        panel.add(txtTanggal);

        JLabel lblAlasan = new JLabel("Alasan Izin");
        lblAlasan.setBounds(20, 195, 100, 25);
        panel.add(lblAlasan);

        JTextArea txtAlasan = new JTextArea();
        txtAlasan.setLineWrap(true);
        txtAlasan.setWrapStyleWord(true);

        JScrollPane scrollAlasan = new JScrollPane(txtAlasan);
        scrollAlasan.setBounds(150, 195, 300, 60);
        panel.add(scrollAlasan);

        JButton btnKirim = new JButton("Kirim");
        btnKirim.setBounds(150, 260, 90, 25);
        panel.add(btnKirim);

        JButton btnReset = new JButton("Reset");
        btnReset.setBounds(250, 260, 90, 25);
        panel.add(btnReset);

        String[] kolom = {
            "NIS", "Nama", "Kelas",
            "Jenis Izin", "Tanggal", "Alasan"
        };

        DefaultTableModel model = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable tabel = new JTable(model);
        JScrollPane scrollTabel = new JScrollPane(tabel);
        scrollTabel.setBounds(30, 360, 675, 150);
        frame.add(scrollTabel);

        JButton btnHapus = new JButton("Hapus Data");
        btnHapus.setBounds(30, 520, 120, 30);
        frame.add(btnHapus);

        btnKirim.addActionListener(e -> {

            String nis = txtNIS.getText().trim();
            String nama = txtNama.getText().trim();
            String kelas = txtKelas.getText().trim();
            String jenis = cbJenis.getSelectedItem().toString();
            String tanggal = txtTanggal.getText().trim();
            String alasan = txtAlasan.getText().trim();

            // Validasi data kosong
            if (nis.isEmpty() || nama.isEmpty()
                    || kelas.isEmpty() || tanggal.isEmpty()
                    || alasan.isEmpty() || cbJenis.getSelectedIndex() == 0) {

                JOptionPane.showMessageDialog(frame,
                        "Semua data harus diisi!");
                return;
            }

            // Validasi NIS hanya angka
            if (!nis.matches("[0-9]+")) {
                JOptionPane.showMessageDialog(frame,
                        "NIS hanya boleh berisi angka!");
                txtNIS.requestFocus();
                return;
            }

            // Validasi nama hanya huruf dan spasi
            if (!nama.matches("[a-zA-Z ]+")) {
                JOptionPane.showMessageDialog(frame,
                        "Nama hanya boleh berisi huruf!");
                txtNama.requestFocus();
                return;
            }

            // Validasi kelas
            if (!kelas.matches("[a-zA-Z0-9-]+")) {
                JOptionPane.showMessageDialog(frame,
                        "Format kelas tidak valid!");
                txtKelas.requestFocus();
                return;
            }

            // Validasi tanggal
            SimpleDateFormat formatTanggal =
                    new SimpleDateFormat("dd-MM-yyyy");

            formatTanggal.setLenient(false);

            try {
                formatTanggal.parse(tanggal);
            } catch (ParseException ex) {
                JOptionPane.showMessageDialog(frame,
                        "Tanggal harus menggunakan format dd-MM-yyyy!");
                txtTanggal.requestFocus();
                return;
            }

            // Memasukkan data ke tabel
            model.addRow(new Object[]{
                nis, nama, kelas, jenis, tanggal, alasan
            });

            JOptionPane.showMessageDialog(frame,
                    "Pengajuan izin berhasil ditambahkan!");

            txtNIS.setText("");
            txtNama.setText("");
            txtKelas.setText("");
            txtTanggal.setText("");
            txtAlasan.setText("");
            cbJenis.setSelectedIndex(0);
        });

        // Tombol reset
        btnReset.addActionListener(e -> {
            txtNIS.setText("");
            txtNama.setText("");
            txtKelas.setText("");
            txtTanggal.setText("");
            txtAlasan.setText("");
            cbJenis.setSelectedIndex(0);
        });

        // Tombol hapus data
        btnHapus.addActionListener(e -> {

            int baris = tabel.getSelectedRow();

            if (baris == -1) {
                JOptionPane.showMessageDialog(frame,
                        "Pilih data yang ingin dihapus!");
            } else {
                int konfirmasi = JOptionPane.showConfirmDialog(
                        frame,
                        "Yakin ingin menghapus data ini?",
                        "Konfirmasi",
                        JOptionPane.YES_NO_OPTION
                );

                if (konfirmasi == JOptionPane.YES_OPTION) {
                    model.removeRow(baris);

                    JOptionPane.showMessageDialog(frame,
                            "Data berhasil dihapus!");
                }
            }
        });

        frame.setVisible(true);
    }
}