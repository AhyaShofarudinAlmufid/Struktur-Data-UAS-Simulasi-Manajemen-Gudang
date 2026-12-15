package Project; // Menyamakan package dengan file BatchPangan, Node, dan LinkedQueue

import javax.swing.*; // Mengimpor komponen GUI Swing (JFrame, JPanel, JButton, JOptionPane, dll)
import java.awt.*;    // Mengimpor pengatur tata letak (CardLayout, BorderLayout, GridLayout, Font)

public class main2 extends JFrame { // Class utama GUI yang mewarisi JFrame

    
    private LinkedQueue stokPangan = new LinkedQueue(); // Objek Sorted Linked List (FEFO) untuk barang pangan
    private ArrayStack tumpukanBarang = new ArrayStack(5);

    // Variabel penyimpan tanggal hari ini (format yyyymmdd)
    private int tanggalHariIni = 20261128;

    // Komponen untuk berpindah layar (CardLayout)
    private CardLayout cardLayout;    // Pengatur pergantian antar panel layar
    private JPanel mainContainer;     // Panel wadah utama penampung semua layar

    // Komponen GUI yang diakses oleh beberapa method
    private JTextField txtTglAwal;    // Kotak input tanggal pada layar pertama
    private JLabel lblInfoTanggal;    // Label penampil tanggal aktif pada layar menu utama

    // Constructor: dijalankan saat aplikasi pertama kali dibuka
    public main2() {
        setTitle("Simulasi Gudang");                    // Mengatur judul jendela aplikasi
        setSize(420, 450);                              // Mengatur lebar 420px dan tinggi 450px
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Menghentikan program saat tombol X diklik
        setLocationRelativeTo(null);                    // Menempatkan jendela tepat di tengah layar

        // Inisialisasi CardLayout sebagai wadah utama
        cardLayout = new CardLayout();                  // Membuat objek pengatur layar
        mainContainer = new JPanel(cardLayout);         // Membuat panel wadah dengan CardLayout

        // Membuat dua layar berbeda
        JPanel panelSetTanggal = buatPanelSetTanggal(); // Menyusun tampilan Layar 1 (Set Tanggal)
        JPanel panelMenuUtama = buatPanelMenuUtama();   // Menyusun tampilan Layar 2 (Menu Utama)

        // Menambahkan kedua layar ke dalam wadah utama
        mainContainer.add(panelSetTanggal, "LAYAR_TANGGAL"); // Daftarkan Layar 1 dengan nama "LAYAR_TANGGAL"
        mainContainer.add(panelMenuUtama, "LAYAR_MENU");     // Daftarkan Layar 2 dengan nama "LAYAR_MENU"

        add(mainContainer);                             // Memasang wadah utama ke dalam JFrame

        // Tampilkan layar set tanggal pertama kali saat program dijalankan
        cardLayout.show(mainContainer, "LAYAR_TANGGAL");
    }

    // --- LAYAR 1: PENGATURAN TANGGAL AWAL ---
    private JPanel buatPanelSetTanggal() {
        JPanel panel = new JPanel(new GridBagLayout());  // Menggunakan GridBagLayout agar posisi komponen di tengah
        GridBagConstraints gbc = new GridBagConstraints(); // Pengatur koordinat baris dan kolom
        gbc.insets = new Insets(8, 8, 8, 8);             // Memberi jarak 8px di sekeliling tiap komponen
        gbc.fill = GridBagConstraints.HORIZONTAL;        // Komponen melebar mengisi ruang horizontal

        JLabel lblJudul = new JLabel("SET TANGGAL HARI INI", SwingConstants.CENTER); // Teks judul layar
        lblJudul.setFont(new Font("SansSerif", Font.BOLD, 16)); // Mengatur huruf tebal ukuran 16

        JLabel lblInstruksi = new JLabel("Masukkan Tanggal (yyyymmdd):", SwingConstants.CENTER); // Teks instruksi
        txtTglAwal = new JTextField(String.valueOf(tanggalHariIni), 15); // Kotak input berisi tanggal default
        txtTglAwal.setHorizontalAlignment(JTextField.CENTER);            // Teks di kotak input rata tengah

        JButton btnMulai = new JButton("Simpan & Masuk ke Menu"); // Tombol simpan tanggal

        // Menata posisi komponen di tengah layar secara vertikal
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(lblJudul, gbc);     // Menempatkan judul di baris 0

        gbc.gridy = 1;
        panel.add(lblInstruksi, gbc); // Menempatkan instruksi di baris 1

        gbc.gridy = 2;
        panel.add(txtTglAwal, gbc);   // Menempatkan kotak input di baris 2

        gbc.gridy = 3;
        panel.add(btnMulai, gbc);     // Menempatkan tombol simpan di baris 3

        // Aksi tombol: Validasi angka lalu pindah ke LAYAR_MENU
        btnMulai.addActionListener(e -> {
            try {
                tanggalHariIni = Integer.parseInt(txtTglAwal.getText().trim()); // Konversi teks ke angka int
                lblInfoTanggal.setText("Tanggal Hari Ini: " + tanggalHariIni);  // Perbarui teks tanggal di Layar 2
                cardLayout.show(mainContainer, "LAYAR_MENU");                   // Pindah ke layar menu utama
            } catch (NumberFormatException ex) { // Jika input bukan angka
                JOptionPane.showMessageDialog(this, "Format tanggal harus berupa angka (yyyymmdd)!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        return panel; // Mengembalikan panel Layar 1
    }

    // --- LAYAR 2: MENU UTAMA ---
    private JPanel buatPanelMenuUtama() {
        JPanel panel = new JPanel(new BorderLayout(10, 10)); // Layout dibagi bagian Atas (NORTH) & Tengah (CENTER)
        panel.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25)); // Padding di pinggir panel

        // Bagian Atas: Info Tanggal Aktif
        lblInfoTanggal = new JLabel("Tanggal Hari Ini: " + tanggalHariIni, SwingConstants.CENTER);
        lblInfoTanggal.setFont(new Font("SansSerif", Font.BOLD, 14)); // Mengatur font label tanggal
        panel.add(lblInfoTanggal, BorderLayout.NORTH); // Pasang label tanggal di bagian atas

        // Bagian Tengah: Daftar 8 Tombol Menu (8 baris, 1 kolom, jarak vertikal 8px)
        JPanel panelTombol = new JPanel(new GridLayout(8, 1, 0, 8));

        JButton btn1 = new JButton("1. Barang Pangan Masuk");
        JButton btn2 = new JButton("2. Barang Pangan Keluar");
        JButton btn3 = new JButton("3. Buang Barang Kadaluwarsa");
        JButton btn4 = new JButton("4. Barang Tumpuk Masuk");
        JButton btn5 = new JButton("5. Barang Tumpuk Keluar");
        JButton btn6 = new JButton("6. Tampilkan Stok dan Tumpukan");
        JButton btn7 = new JButton("7. Ubah Tanggal Hari Ini");
        JButton btn8 = new JButton("8. Keluar");

        // Tambahkan semua tombol ke panelTombol
        panelTombol.add(btn1);
        panelTombol.add(btn2);
        panelTombol.add(btn3);
        panelTombol.add(btn4);
        panelTombol.add(btn5);
        panelTombol.add(btn6);
        panelTombol.add(btn7);
        panelTombol.add(btn8);

        panel.add(panelTombol, BorderLayout.CENTER); // Pasang kumpulan tombol di bagian tengah

        // --- AKSI MASING-MASING TOMBOL 
        btn1.addActionListener(e -> prosesPanganMasuk());      // AKTIF: Tambah barang pangan (FEFO)
        btn2.addActionListener(e -> prosesPanganKeluar());     // AKTIF: Keluarkan barang pangan terdepan
        btn3.addActionListener(e -> prosesBuangKadaluwarsa());      // 
        btn4.addActionListener(e -> prosesTumpukMasuk());           // 
        btn5.addActionListener(e -> prosesTumpukKeluar());    // 
        btn6.addActionListener(e -> tampilkanStokDanTumpukan());    // AKTIF: Tampilkan isi LinkedQueue pangan

        // Menu 7 mengembalikan pengguna ke layar set tanggal
        btn7.addActionListener(e -> {
            txtTglAwal.setText(String.valueOf(tanggalHariIni)); // Isi kotak teks dengan tanggal saat ini
            cardLayout.show(mainContainer, "LAYAR_TANGGAL");    // Kembali ke Layar 1
        });

        // Menu 8 menutup aplikasi
        btn8.addActionListener(e -> System.exit(0));

        return panel; // Mengembalikan panel Layar 2
    }

    // MENU 1: Memasukkan batch pangan baru dan menyisipkannya secara terurut (FEFO)
    private void prosesPanganMasuk() {
        JTextField txtKode = new JTextField();   // Kolom input kode barang
        JTextField txtNama = new JTextField();   // Kolom input nama barang
        JTextField txtJumlah = new JTextField(); // Kolom input jumlah unit
        JTextField txtExp = new JTextField();    // Kolom input tanggal kedaluwarsa

        // Mengelompokkan label dan kotak input menjadi satu form dialog
        Object[] form = {
            "Kode Batch (contoh: PGN-001):", txtKode,
            "Nama Barang Pangan:", txtNama,
            "Jumlah Unit:", txtJumlah,
            "Tanggal Kedaluwarsa (yyyymmdd):", txtExp
        };

        // Menampilkan dialog input dengan tombol OK dan Cancel
        int pilih = JOptionPane.showConfirmDialog(this, form, "1. Barang Pangan Masuk", JOptionPane.OK_CANCEL_OPTION);

        if (pilih == JOptionPane.OK_OPTION) { // Jika pengguna menekan OK
            try {
                String kode = txtKode.getText().trim(); // Mengambil teks kode barang
                String nama = txtNama.getText().trim(); // Mengambil teks nama barang
                int jumlah = Integer.parseInt(txtJumlah.getText().trim()); // Mengubah teks jumlah menjadi int
                int tglExp = Integer.parseInt(txtExp.getText().trim());    // Mengubah teks tanggal menjadi int

                // Cek agar kode/nama tidak kosong dan jumlah bernilai positif
                if (kode.isEmpty() || nama.isEmpty() || jumlah <= 0) {
                    JOptionPane.showMessageDialog(this, "Kode/Nama tidak boleh kosong dan jumlah harus > 0!", "Input Salah", JOptionPane.ERROR_MESSAGE);
                    return; // Batalkan penyimpanan jika tidak valid
                }

                BatchPangan batchBaru = new BatchPangan(kode, nama, jumlah, tglExp); // Membuat objek BatchPangan baru
                stokPangan.insertSorted(batchBaru); // Menyisipkan objek ke LinkedQueue secara terurut FEFO

                JOptionPane.showMessageDialog(this, "Barang pangan tersimpan (FEFO):\n" + batchBaru.toString(), "Berhasil", JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException ex) { // Menangkap error jika jumlah atau tanggal diisi huruf
                JOptionPane.showMessageDialog(this, "Jumlah dan Tanggal Kedaluwarsa harus berupa angka!", "Error Input", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // MENU 2: Mengeluarkan batch pangan paling depan (kedaluwarsa terdekat)
    private void prosesPanganKeluar() {
        BatchPangan keluar = stokPangan.dequeue(); // Mengambil dan menghapus node terdepan (head) dari LinkedQueue

        if (keluar == null) { // Jika antrean stok pangan sedang kosong
            JOptionPane.showMessageDialog(this, "Stok barang pangan masih kosong!", "Info", JOptionPane.INFORMATION_MESSAGE);
            return; // Hentikan proses
        }

        // Sesuai rancangan proposal: beri peringatan jika batch yang keluar sudah lewat tanggal hari ini
        if (keluar.tglKedaluwarsa < tanggalHariIni) {
            JOptionPane.showMessageDialog(this,
                    "Batch dikeluarkan:\n" + keluar.toString()
                    + "\n\nPERINGATAN: Barang ini sudah kedaluwarsa (gunakan Menu 3 jika sudah tersedia).",
                    "Peringatan Kedaluwarsa", JOptionPane.WARNING_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Barang pangan berhasil dikeluarkan (FEFO):\n" + keluar.toString(),
                    "Barang Keluar", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // MENU 3: Membuang seluruh batch pangan yang sudah melewati tanggalHariIni
    private void prosesBuangKadaluwarsa() {
        if (stokPangan.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Stok barang pangan kosong, tidak ada yang diperiksa.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int jumlahDibuang = stokPangan.removeExpired(tanggalHariIni);

        if (jumlahDibuang > 0) {
            JOptionPane.showMessageDialog(this,
                    "Pembersihan selesai!\nTotal batch kedaluwarsa yang dibuang: " + jumlahDibuang + " batch.",
                    "Barang Kedaluwarsa Dibuang", JOptionPane.WARNING_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Tidak ada barang pangan yang kedaluwarsa per tanggal " + tanggalHariIni + ".",
                    "Stok Aman", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // MENU 4: Menumpuk barang baru ke posisi paling atas ArrayStack (LIFO)
    private void prosesTumpukMasuk() {
        // Cek kapasitas tumpukan menggunakan objek tumpukanBarang (ArrayStack)
        if (tumpukanBarang.isFull()) {
            JOptionPane.showMessageDialog(this,
                    "Tumpukan barang sudah PENUH! Keluarkan barang teratas terlebih dahulu.",
                    "Tumpukan Penuh", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JTextField txtKode = new JTextField();
        JTextField txtNama = new JTextField();
        JTextField txtBerat = new JTextField();

        Object[] form = {
            "Kode Barang (contoh: BT-001):", txtKode,
            "Nama Barang Tumpuk:", txtNama,
            "Berat Barang (kg):", txtBerat
        };

        int pilih = JOptionPane.showConfirmDialog(this, form, "4. Barang Tumpuk Masuk", JOptionPane.OK_CANCEL_OPTION);

        if (pilih == JOptionPane.OK_OPTION) {
            try {
                String kode = txtKode.getText().trim();
                String nama = txtNama.getText().trim();
                double berat = Double.parseDouble(txtBerat.getText().trim());

                if (kode.isEmpty() || nama.isEmpty() || berat <= 0) {
                    JOptionPane.showMessageDialog(this, "Kode/Nama tidak boleh kosong dan berat harus lebih dari 0!", "Input Salah", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                BarangTumpuk barangBaru = new BarangTumpuk(kode, nama, berat);
                boolean berhasil = tumpukanBarang.push(barangBaru);

                if (berhasil) {
                    JOptionPane.showMessageDialog(this,
                            "Barang berhasil ditumpuk di posisi teratas (LIFO):\n" + barangBaru.toString(),
                            "Berhasil", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "Gagal menumpuk barang karena kapasitas penuh.", "Gagal", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Berat barang harus berupa angka (contoh: 25.5)!", "Error Input", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // MENU 5: Mengeluarkan barang dari posisi paling atas ArrayStack (LIFO)
    private void prosesTumpukKeluar() {
        BarangTumpuk diambil = tumpukanBarang.pop();

        if (diambil == null) {
            JOptionPane.showMessageDialog(this, "Tumpukan barang masih kosong!", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        JOptionPane.showMessageDialog(this,
                "Barang paling atas berhasil diambil (LIFO):\n" + diambil.toString(),
                "Barang Tumpuk Keluar", JOptionPane.INFORMATION_MESSAGE);
    }

    // MENU 6 : Menampilkan isi stok barang pangan dari LinkedQueue
    private void tampilkanStokDanTumpukan() {
        String isiLaporan = "Tanggal Hari Ini: " + tanggalHariIni + "\n\n"
                + "=== DAFTAR STOK BARANG PANGAN (Urutan FEFO) ===\n"
                + stokPangan.getInfoStok() + "\n"
                + "=== DAFTAR TUMPUKAN BARANG (Urutan LIFO - Atas ke Bawah) ===\n"
                + tumpukanBarang.getInfoTumpukan();

        // Menggunakan JTextArea di dalam JScrollPane agar tampilan daftar rapi
        JTextArea areaTeks = new JTextArea(isiLaporan, 12, 42);
        areaTeks.setEditable(false); // Mencegah teks diedit oleh pengguna
        areaTeks.setFont(new Font("Monospaced", Font.PLAIN, 12)); // Font sejajar untuk daftar data

        JScrollPane scrollPane = new JScrollPane(areaTeks); // Menambahkan scrollbar jika daftar panjang
        JOptionPane.showMessageDialog(this, scrollPane, "6. Tampilkan Stok Pangan", JOptionPane.INFORMATION_MESSAGE);
    }

    
    private void tampilkanPesanBelumDiisi(String namaMenu) {
        JOptionPane.showMessageDialog(this, "Fitur [" + namaMenu + "] .");
    }

    // Method utama untuk menjalankan aplikasi
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new main2().setVisible(true); // Menampilkan jendela GUI main2
        });
    }
}