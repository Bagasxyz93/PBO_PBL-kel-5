package FormTambahMateri;

import Backend.DBHelper;
import Backend.Materi;
import FormLogin.JframeMentor;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

public class TambahMateri {

    // Menyimpan indeks baris tabel yang sedang dipilih saat tombol Edit diklik (-1 artinya belum ada yang dipilih)
    private static int selectedRow = -1;

    // Menyimpan daftar objek Materi utuh dari database (termasuk ID Primary Key) agar sinkron dengan baris JTable
    private static ArrayList<Materi> daftarMateriDB = new ArrayList<>();

    // Menyimpan pasangan ID Program dan Nama Program dari database (contoh: 1 -> "Web Development")
    private static Map<Integer, String> mapNamaProgram = new HashMap<>();

    // Class pembantu agar JComboBox menampilkan nama program di layar, tetapi tetap menyimpan ID-nya di belakang layar
    private static class ProgramItem {
        int id;
        String nama;

        ProgramItem(int id, String nama) {
            this.id = id;
            this.nama = nama;
        }

        // Method toString() otomatis dipanggil oleh JComboBox untuk menentukan teks yang tampil di dropdown
        @Override
        public String toString() {
            return nama;
        }
    }

    // Method main agar file ini tetap bisa dijalankan langsung secara mandiri saat testing
    public static void main(String[] args) {
        tampilForm("Mentor");
    }

    // Method utama untuk menampilkan form (dipanggil dari JframeMentor sambil membawa nama mentor yang login)
    public static void tampilForm(String nama) {
        selectedRow = -1;

        // Mencari ID mentor di tabel users berdasarkan nama yang login agar relasi Foreign Key (mentor_id) valid
        int currentMentorId = cariMentorId(nama);

        // 1. Inisialisasi JFrame (jendela utama)
        JFrame frame = new JFrame();
        frame.setSize(850, 650);
        frame.setTitle("Aplikasi Unggah Materi Pembelajaran");
        frame.setLocationRelativeTo(null); // Posisi jendela tepat di tengah layar
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null); // Menggunakan posisi koordinat manual (setBounds)

        // 2. Pembuatan Label keterangan untuk setiap input
        JLabel lblJudulHalaman = new JLabel("Unggah Materi Pembelajaran");
        lblJudulHalaman.setBounds(30, 15, 300, 25);
        frame.add(lblJudulHalaman);

        JLabel lblJudulMateri = new JLabel("Judul Materi / Topik Modul");
        lblJudulMateri.setBounds(30, 55, 180, 25);
        frame.add(lblJudulMateri);

        JLabel lblProgram = new JLabel("Program Sasaran");
        lblProgram.setBounds(30, 95, 180, 25);
        frame.add(lblProgram);

        JLabel lblDurasi = new JLabel("Estimasi Durasi Belajar");
        lblDurasi.setBounds(30, 135, 180, 25);
        frame.add(lblDurasi);

        JLabel lblKategori = new JLabel("Kategori / Topik Keahlian");
        lblKategori.setBounds(30, 175, 180, 25);
        frame.add(lblKategori);

        JLabel lblDeskripsi = new JLabel("Deskripsi Materi");
        lblDeskripsi.setBounds(30, 215, 250, 25);
        frame.add(lblDeskripsi);

        // 3. Pembuatan Komponen Input Form
        JTextField txtJudulMateri = new JTextField();
        txtJudulMateri.setBounds(230, 55, 550, 25);
        frame.add(txtJudulMateri);

        // Dropdown Program Sasaran diisi otomatis dari tabel 'program' di database
        JComboBox<ProgramItem> cmbProgram = new JComboBox<>();
        cmbProgram.setBounds(230, 95, 550, 25);
        muatDaftarProgram(cmbProgram);
        frame.add(cmbProgram);

        // Kotak input durasi khusus angka Menit
        JTextField txtDurasi = new JTextField();
        txtDurasi.setBounds(230, 135, 120, 25);
        frame.add(txtDurasi);

        // Validasi Real-Time:
        // Memblokir huruf, simbol, dan angka 0 di awal (leading zero), tetapi tetap mengizinkan angka seperti 10, 30, 60
        ((AbstractDocument) txtDurasi.getDocument()).setDocumentFilter(new DocumentFilter() {
            @Override
            public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr)
                    throws BadLocationException {
                if (string == null) return;

                // Mengambil teks yang sudah ada di kotak input, lalu menyisipkan teks baru sesuai posisi kursor
                String teksLama = fb.getDocument().getText(0, fb.getDocument().getLength());
                StringBuilder sb = new StringBuilder(teksLama);
                sb.insert(offset, string);
                String calonTeks = sb.toString();

                // Hanya izinkan jika kosong atau digit pertamanya 1-9 diikuti angka 0-9
                if (calonTeks.isEmpty() || calonTeks.matches("[1-9]\\d*")) {
                    super.insertString(fb, offset, string, attr);
                }
            }

            @Override
            public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs)
                    throws BadLocationException {
                if (text == null) return;

                // Mengambil teks yang sudah ada, lalu mensimulasikan penggantian/pengetikan karakter baru
                String teksLama = fb.getDocument().getText(0, fb.getDocument().getLength());
                StringBuilder sb = new StringBuilder(teksLama);
                sb.replace(offset, offset + length, text);
                String calonTeks = sb.toString();

                // Hanya izinkan jika kosong (misal saat dihapus/reset) atau digit pertamanya 1-9
                if (calonTeks.isEmpty() || calonTeks.matches("[1-9]\\d*")) {
                    super.replace(fb, offset, length, text, attrs);
                }
            }
        });

        // Label satuan tetap "Menit" di samping kotak input durasi
        JLabel lblSatuanMenit = new JLabel("Menit");
        lblSatuanMenit.setBounds(360, 135, 60, 25);
        frame.add(lblSatuanMenit);

        // Dropdown Kategori / Topik Keahlian
        String[] daftarKategori = {
            "Pemrograman Web & API",
            "UI/UX Design & Prototype",
            "Logika & Algoritma"
        };
        JComboBox<String> cmbKategori = new JComboBox<>(daftarKategori);
        cmbKategori.setBounds(230, 175, 550, 25);
        frame.add(cmbKategori);

        // Area teks deskripsi materi dengan scrollbar
        JTextArea txtDeskripsi = new JTextArea();
        txtDeskripsi.setLineWrap(true); // Teks otomatis turun baris jika mencapai batas kanan
        txtDeskripsi.setWrapStyleWord(true); // Memotong baris berdasarkan kata, bukan membelah huruf
        JScrollPane scrollDeskripsi = new JScrollPane(txtDeskripsi);
        scrollDeskripsi.setBounds(230, 215, 550, 75);
        frame.add(scrollDeskripsi);

        // 4. Pembuatan Tombol CRUD dan Tombol Kembali ke Dashboard Mentor
        JButton btnCreate = new JButton("Create");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnEdit = new JButton("Edit");
        JButton btnView = new JButton("View");
        JButton btnKembali = new JButton("Kembali");

        // Tombol Update dan Delete dinonaktifkan di awal sampai user menekan tombol Edit pada salah satu baris
        btnUpdate.setEnabled(false);
        btnDelete.setEnabled(false);

        btnCreate.setBounds(30, 310, 100, 30);
        btnUpdate.setBounds(140, 310, 100, 30);
        btnDelete.setBounds(250, 310, 100, 30);
        btnEdit.setBounds(360, 310, 100, 30);
        btnView.setBounds(470, 310, 100, 30);
        btnKembali.setBounds(680, 310, 100, 30);

        frame.add(btnCreate);
        frame.add(btnUpdate);
        frame.add(btnDelete);
        frame.add(btnEdit);
        frame.add(btnView);
        frame.add(btnKembali);

        // 5. Pengaturan Model Tabel dan JTable
        String[] kolom = {"Judul Materi", "Program", "Durasi", "Kategori", "Deskripsi"};
        DefaultTableModel model = new DefaultTableModel(kolom, 0) {
            // Mengunci sel tabel agar tidak bisa diketik/diubah langsung dengan double-click
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable tabel = new JTable(model);
        tabel.setAutoResizeMode(JTable.AUTO_RESIZE_OFF); // Memungkinkan tabel digeser horizontal (scrollbar bawah)
        tabel.getColumnModel().getColumn(0).setPreferredWidth(180);
        tabel.getColumnModel().getColumn(1).setPreferredWidth(120);
        tabel.getColumnModel().getColumn(2).setPreferredWidth(90);
        tabel.getColumnModel().getColumn(3).setPreferredWidth(160);
        tabel.getColumnModel().getColumn(4).setPreferredWidth(250);

        JScrollPane scrollPane = new JScrollPane(tabel);
        scrollPane.setBounds(30, 365, 750, 220);
        frame.add(scrollPane);

        // Mengisi tabel saat form pertama kali dibuka dengan data yang ada di PostgreSQL
        refreshTabel(model);

        // 6. Event Tombol CREATE: Memvalidasi input dan menyimpan data baru ke PostgreSQL
        btnCreate.addActionListener(e -> {
            String judul = txtJudulMateri.getText().trim();
            ProgramItem programDipilih = (ProgramItem) cmbProgram.getSelectedItem();
            String durasiInput = txtDurasi.getText().trim();
            String kategori = cmbKategori.getSelectedItem().toString();
            String deskripsi = txtDeskripsi.getText().trim();

            if (programDipilih == null) {
                JOptionPane.showMessageDialog(frame, "Data Program di database masih kosong! Tambahkan Program terlebih dahulu.");
                return;
            }

            if (judul.isEmpty() || durasiInput.isEmpty() || deskripsi.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Semua data materi harus diisi!");
                return;
            }

            // Validasi lapisan kedua untuk memastikan durasi berupa angka positif
            int menit;
            try {
                menit = Integer.parseInt(durasiInput);
                if (menit <= 0) {
                    JOptionPane.showMessageDialog(frame, "Durasi belajar harus lebih dari 0 menit!");
                    return;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Estimasi durasi harus diisi angka (dalam menit)!");
                return;
            }

            // Membungkus input ke dalam objek model Backend.Materi
            Materi baru = new Materi();
            baru.setMentorId(currentMentorId);
            baru.setProgramId(programDipilih.id);
            baru.setJudul(judul);
            baru.setKontenMateri(gabungKonten(kategori, menit, deskripsi)); // Gabung kategori + durasi + deskripsi
            baru.setFileMateri("-"); // Nilai default karena form belum memiliki fitur upload file
            baru.setTanggalPublikasi(Date.valueOf(LocalDate.now())); // Otomatis mengisi tanggal hari ini

            // Menjalankan perintah INSERT ke database via Materi.save()
            if (baru.save()) {
                refreshTabel(model);
                resetForm(txtJudulMateri, cmbProgram, txtDurasi, cmbKategori,
                          txtDeskripsi, btnCreate, btnUpdate, btnDelete);
                JOptionPane.showMessageDialog(frame, "Materi berhasil disimpan ke database!");
            } else {
                JOptionPane.showMessageDialog(frame, "Gagal menyimpan materi ke database! Cek koneksi atau relasi ID.");
            }
        });

        // 7. Event Tombol EDIT: Memindahkan data dari baris tabel yang dipilih ke kotak input form
        btnEdit.addActionListener(e -> {
            int row = tabel.getSelectedRow();

            if (row != -1) {
                selectedRow = row;
                Materi m = daftarMateriDB.get(row);

                txtJudulMateri.setText(m.getJudul());

                // Mencocokkan programId milik materi dengan item di dropdown cmbProgram
                for (int i = 0; i < cmbProgram.getItemCount(); i++) {
                    if (cmbProgram.getItemAt(i).id == m.getProgramId()) {
                        cmbProgram.setSelectedIndex(i);
                        break;
                    }
                }

                // Mengambil angka murni saja tanpa angka 0 di depan agar lolos aturan DocumentFilter saat dimasukkan ke txtDurasi
                String durasiAngka = model.getValueAt(row, 2).toString()
                        .replaceAll("[^0-9]", "")
                        .replaceFirst("^0+", "");
                txtDurasi.setText(durasiAngka);

                String kategoriTabel = model.getValueAt(row, 3).toString();
                cmbKategori.setSelectedItem(kategoriTabel);

                txtDeskripsi.setText(model.getValueAt(row, 4).toString());

                // Mengubah mode tombol menjadi mode Edit (Create mati, Update & Delete aktif)
                btnCreate.setEnabled(false);
                btnUpdate.setEnabled(true);
                btnDelete.setEnabled(true);
            } else {
                JOptionPane.showMessageDialog(frame, "Pilih materi pada tabel terlebih dahulu!");
            }
        });

        // 8. Event Tombol UPDATE: Menyimpan perubahan data yang sedang diedit ke PostgreSQL
        btnUpdate.addActionListener(e -> {
            if (selectedRow != -1) {
                String judul = txtJudulMateri.getText().trim();
                ProgramItem programDipilih = (ProgramItem) cmbProgram.getSelectedItem();
                String durasiInput = txtDurasi.getText().trim();
                String kategori = cmbKategori.getSelectedItem().toString();
                String deskripsi = txtDeskripsi.getText().trim();

                if (programDipilih == null) {
                    JOptionPane.showMessageDialog(frame, "Data Program belum tersedia!");
                    return;
                }

                if (judul.isEmpty() || durasiInput.isEmpty() || deskripsi.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Semua data materi harus diisi!");
                    return;
                }

                int menit;
                try {
                    menit = Integer.parseInt(durasiInput);
                    if (menit <= 0) {
                        JOptionPane.showMessageDialog(frame, "Durasi belajar harus lebih dari 0 menit!");
                        return;
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Estimasi durasi harus diisi angka (dalam menit)!");
                    return;
                }

                // Mengambil objek Materi yang lama (agar atribut 'id' Primary Key-nya tetap terbawa untuk klausa WHERE id = ?)
                Materi target = daftarMateriDB.get(selectedRow);
                target.setProgramId(programDipilih.id);
                target.setJudul(judul);
                target.setKontenMateri(gabungKonten(kategori, menit, deskripsi));
                if (target.getFileMateri() == null || target.getFileMateri().isEmpty()) {
                    target.setFileMateri("-");
                }
                if (target.getTanggalPublikasi() == null) {
                    target.setTanggalPublikasi(Date.valueOf(LocalDate.now()));
                }

                // Menjalankan perintah UPDATE ke database via Materi.update()
                if (target.update()) {
                    refreshTabel(model);
                    resetForm(txtJudulMateri, cmbProgram, txtDurasi, cmbKategori,
                              txtDeskripsi, btnCreate, btnUpdate, btnDelete);
                    JOptionPane.showMessageDialog(frame, "Materi berhasil diperbarui di database!");
                } else {
                    JOptionPane.showMessageDialog(frame, "Gagal memperbarui materi di database!");
                }
            }
        });

        // 9. Event Tombol DELETE: Menghapus data terpilih dari PostgreSQL
        btnDelete.addActionListener(e -> {
            if (selectedRow != -1) {
                int konfirmasi = JOptionPane.showConfirmDialog(
                    frame, "Apakah kamu yakin ingin menghapus materi ini dari database?",
                    "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION
                );

                if (konfirmasi == JOptionPane.YES_OPTION) {
                    Materi target = daftarMateriDB.get(selectedRow);
                    // Menjalankan perintah DELETE FROM materi WHERE id = ?
                    if (target.delete()) {
                        refreshTabel(model);
                        resetForm(txtJudulMateri, cmbProgram, txtDurasi, cmbKategori,
                                  txtDeskripsi, btnCreate, btnUpdate, btnDelete);
                        JOptionPane.showMessageDialog(frame, "Materi berhasil dihapus!");
                    } else {
                        JOptionPane.showMessageDialog(frame, "Gagal menghapus materi dari database!");
                    }
                }
            }
        });

        // 10. Event Tombol VIEW: Menampilkan seluruh detail baris yang dipilih dalam dialog pop-up
        btnView.addActionListener(e -> {
            int row = tabel.getSelectedRow();

            if (row != -1) {
                String detail = "Judul Materi : " + model.getValueAt(row, 0)
                    + "\nProgram Sasaran : " + model.getValueAt(row, 1)
                    + "\nEstimasi Durasi : " + model.getValueAt(row, 2)
                    + "\nKategori : " + model.getValueAt(row, 3)
                    + "\nDeskripsi : " + model.getValueAt(row, 4);

                JOptionPane.showMessageDialog(
                    frame, detail, "Detail Materi", JOptionPane.INFORMATION_MESSAGE
                );
            } else {
                JOptionPane.showMessageDialog(frame, "Pilih materi pada tabel terlebih dahulu!");
            }
        });

        // 11. Event Tombol KEMBALI: Menutup form materi dan kembali ke Dashboard Mentor
        btnKembali.addActionListener(e -> {
            frame.dispose();
            JframeMentor.tampilForm(nama);
        });

        // 12. Menampilkan jendela ke layar
        frame.setVisible(true);
    }

    // Method untuk mengambil daftar program dari tabel 'program' di database ke dalam JComboBox & HashMap
    private static void muatDaftarProgram(JComboBox<ProgramItem> cmbProgram) {
        cmbProgram.removeAllItems();
        mapNamaProgram.clear();

        String sql = "SELECT * FROM program ORDER BY id";
        try (Connection conn = DBHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int idProg = rs.getInt(1);         // Kolom ke-1 tabel program: id (indeks JDBC mulai dari 1)
                String namaProg = rs.getString(2); // Kolom ke-2 tabel program: nama program
                cmbProgram.addItem(new ProgramItem(idProg, namaProg));
                mapNamaProgram.put(idProg, namaProg); // Disimpan ke Map agar mudah dicari saat mengisi JTable
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Method untuk mencari ID akun mentor yang sedang login di tabel 'users' agar mentor_id di tabel materi valid
    private static int cariMentorId(String nama) {
        String sqlCari = "SELECT id FROM users WHERE username = ? OR nama = ? LIMIT 1";
        try (Connection conn = DBHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sqlCari)) {
            ps.setString(1, nama);
            ps.setString(2, nama);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id");
                }
            }
        } catch (SQLException e) {
            // Jika nama kolom berbeda, lanjut ke query cadangan di bawah
        }

        // Query cadangan: mengambil ID user pertama yang tersedia jika form dijalankan langsung dari main()
        String sqlFallback = "SELECT id FROM users ORDER BY id LIMIT 1";
        try (Connection conn = DBHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sqlFallback);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt("id");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 1;
    }

    // Method untuk menggabungkan Kategori, Durasi, dan Deskripsi menjadi satu teks agar muat di kolom 'konten_materi' database
    private static String gabungKonten(String kategori, int menit, String deskripsi) {
        return "[Kategori: " + kategori + " | Durasi: " + menit + " Menit]\n" + deskripsi;
    }

    // Method untuk memecah kembali teks dari kolom 'konten_materi' database menjadi array [Kategori, Durasi, Deskripsi]
    private static String[] pecahKonten(String kontenRaw) {
        if (kontenRaw != null && kontenRaw.startsWith("[Kategori: ") && kontenRaw.contains("]\n")) {
            int batasHeader = kontenRaw.indexOf("]\n");
            String header = kontenRaw.substring(11, batasHeader); // Mengambil teks di dalam kurung siku setelah "[Kategori: "
            String deskripsi = kontenRaw.substring(batasHeader + 2); // Mengambil isi deskripsi setelah baris baru

            String[] bagian = header.split(" \\| Durasi: ");
            if (bagian.length == 2) {
                return new String[]{bagian[0], bagian[1], deskripsi};
            }
        }
        // Nilai bawaan jika ada data lama di database yang belum memakai format tag di atas
        return new String[]{"Pemrograman Web & API", "60 Menit", (kontenRaw != null ? kontenRaw : "")};
    }

    // Method untuk menyegarkan isi JTable dengan mengambil ulang seluruh data terbaru dari database
    private static void refreshTabel(DefaultTableModel model) {
        model.setRowCount(0); // Mengosongkan seluruh baris tabel sebelum diisi ulang
        daftarMateriDB = Materi.getAll(); // Mengambil data terbaru dari PostgreSQL

        for (Materi m : daftarMateriDB) {
            // Mengubah angka program_id (misal: 1) menjadi nama program (misal: "Web Development") lewat HashMap
            String namaProgram = mapNamaProgram.getOrDefault(m.getProgramId(), "Program #" + m.getProgramId());
            String[] parsed = pecahKonten(m.getKontenMateri());

            model.addRow(new Object[]{
                m.getJudul(),
                namaProgram,
                parsed[1], // Indeks 1 = Durasi (contoh: "60 Menit")
                parsed[0], // Indeks 0 = Kategori
                parsed[2]  // Indeks 2 = Deskripsi murni
            });
        }
    }

    // Method untuk mengosongkan seluruh input form dan mengembalikan tombol ke mode Create awal
    private static void resetForm(
        JTextField txtJudulMateri, JComboBox<ProgramItem> cmbProgram, JTextField txtDurasi,
        JComboBox<String> cmbKategori, JTextArea txtDeskripsi,
        JButton btnCreate, JButton btnUpdate, JButton btnDelete
    ) {
        txtJudulMateri.setText("");
        if (cmbProgram.getItemCount() > 0) {
            cmbProgram.setSelectedIndex(0);
        }
        txtDurasi.setText("");
        cmbKategori.setSelectedIndex(0);
        txtDeskripsi.setText("");
        selectedRow = -1;

        btnCreate.setEnabled(true);
        btnUpdate.setEnabled(false);
        btnDelete.setEnabled(false);
    }
}