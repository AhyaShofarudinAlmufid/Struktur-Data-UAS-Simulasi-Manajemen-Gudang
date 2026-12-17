# Simulasi Gudang (FEFO & LIFO)
1. Syahrial Azrul Yuska (250605110024)
2. Ahya Shofarudin Almufid (250605110025)
Kelas: Reguler A & Praktikum B

Aplikasi desktop berbasis **Java Swing** untuk mensimulasikan pengelolaan gudang dengan dua jenis penanganan barang menggunakan struktur data kustom (tanpa koleksi `java.util`):

1. **Barang Pangan (FEFO — *First Expired, First Out*):** Menggunakan *Sorted Linked List Queue* (`LinkedQueue`) yang otomatis mengurutkan setiap batch berdasarkan tanggal kedaluwarsa terdekat di posisi paling depan (`head`).
2. **Barang Tumpuk (LIFO — *Last In, First Out*):** Menggunakan *Stack* berbasis *array* (`ArrayStack`) berkapasitas maksimum **5 tingkat**.

---

## Fitur Utama

Aplikasi menggunakan `CardLayout` untuk berpindah antara dua layar dalam satu jendela `JFrame` (`420 x 450` piksel): **`LAYAR_TANGGAL`** (pengaturan tanggal aktif) dan **`LAYAR_MENU`** (menu utama).

| No | Menu | Method di `main2.java` | Deskripsi |
| :--- | :--- | :--- | :--- |
| 1 | **Barang Pangan Masuk** | `prosesPanganMasuk()` | Menerima input kode, nama, jumlah unit, dan tanggal kedaluwarsa (`yyyymmdd`), lalu menyisipkannya secara terurut FEFO ke `LinkedQueue` via `insertSorted()`. |
| 2 | **Barang Pangan Keluar** | `prosesPanganKeluar()` | Mengeluarkan batch paling depan (`head`) via `dequeue()` dan memunculkan peringatan jika `tglKedaluwarsa < tanggalHariIni`. |
| 3 | **Buang Barang Kadaluwarsa** | `prosesBuangKadaluwarsa()` | Mengecek `isEmpty()`, lalu membuang seluruh batch kedaluwarsa di bagian depan antrean sekaligus via `removeExpired(tanggalHariIni)`. |
| 4 | **Barang Tumpuk Masuk** | `prosesTumpukMasuk()` | Mengecek `isFull()`, menerima input kode, nama, dan berat barang (kg), lalu menumpuknya di posisi paling atas (`top`) via `push()`. |
| 5 | **Barang Tumpuk Keluar** | `prosesTumpukKeluar()` | Mengambil dan menghapus barang pada posisi paling atas tumpukan via `pop()`. |
| 6 | **Tampilkan Stok dan Tumpukan** | `tampilkanStokDanTumpukan()` | Menampilkan tanggal aktif, seluruh daftar stok pangan (urutan FEFO), dan isi tumpukan barang (atas ke bawah) di dalam `JTextArea` dengan `JScrollPane`. |
| 7 | **Ubah Tanggal Hari Ini** | Aksi tombol `btn7` | Mengisi kotak input `txtTglAwal` dengan tanggal aktif saat ini lalu berpindah kembali ke layar `LAYAR_TANGGAL` untuk mengubah `tanggalHariIni`. |
| 8 | **Keluar** | `System.exit(0)` | Menutup aplikasi. |

---

## Struktur Proyek

Seluruh file sumber berada di dalam package `Project`:

```text
Project/
├── main2.java          # Antarmuka GUI (Swing), navigasi CardLayout, dan validasi input
├── BatchPangan.java    # Model data satu batch barang pangan
├── Node.java           # Simpul pembungkus BatchPangan untuk LinkedQueue
├── LinkedQueue.java    # Implementasi Sorted Linked List Queue (FEFO)
├── BarangTumpuk.java   # Model data satu unit barang tumpuk
└── ArrayStack.java     # Implementasi Stack berbasis array (LIFO)
```

### Ringkasan Class & Method Aktif

| File | Atribut Utama | Method Utama |
| :--- | :--- | :--- |
| **`main2.java`** | `stokPangan`, `tumpukanBarang` (`new ArrayStack(5)`), `tanggalHariIni` (default `20261128`), `cardLayout`, `mainContainer`, `txtTglAwal`, `lblInfoTanggal` | `main2()`, `buatPanelSetTanggal()`, `buatPanelMenuUtama()`, `prosesPanganMasuk()`, `prosesPanganKeluar()`, `prosesBuangKadaluwarsa()`, `prosesTumpukMasuk()`, `prosesTumpukKeluar()`, `tampilkanStokDanTumpukan()`, `main()` |
| **`LinkedQueue.java`** | `head` (`Node`, default `null`) | `isEmpty()`, `insertSorted(BatchPangan b)`, `dequeue()`, `removeExpired(int tanggalHariIni)`, `getInfoStok()` |
| **`Node.java`** | `data` (`BatchPangan`), `next` (`Node`) | `Node(BatchPangan data)` |
| **`BatchPangan.java`** | `kode`, `nama`, `jumlah`, `tglKedaluwarsa` | `BatchPangan(...)`, `toString()` |
| **`ArrayStack.java`** | `data` (`BarangTumpuk[]`), `top` (default `-1`) | `ArrayStack(int kapasitas)`, `isFull()`, `isEmpty()`, `push(BarangTumpuk b)`, `pop()`, `getInfoTumpukan()` |
| **`BarangTumpuk.java`** | `kode`, `nama`, `berat` (`double`) | `BarangTumpuk(...)`, `toString()` |

---

## Kompleksitas Waktu Operasi

| Struktur Data | Method | Kompleksitas | Keterangan |
| :--- | :--- | :--- | :--- |
| `LinkedQueue` | `isEmpty()` | O(1) | Pengecekan langsung `head == null`. |
| `LinkedQueue` | `insertSorted(b)` | O(1) / O(n) | O(1) jika antrean kosong atau tanggal lebih awal dari `head`; O(n) jika menelusuri ke tengah/akhir. |
| `LinkedQueue` | `dequeue()` | O(1) | Mengambil `head.data` dan menggeser `head = head.next`. |
| `LinkedQueue` | `removeExpired(tanggalHariIni)` | O(k) | Menghapus sebanyak k batch kedaluwarsa di depan lalu berhenti otomatis saat bertemu batch aman. |
| `LinkedQueue` | `getInfoStok()` | O(n) | Menelusuri seluruh simpul untuk menyusun teks daftar stok. |
| `ArrayStack` | `isEmpty()`, `isFull()` | O(1) | Pengecekan langsung indeks `top` terhadap `-1` dan `data.length - 1`. |
| `ArrayStack` | `push(b)`, `pop()` | O(1) | Operasi langsung pada indeks `top`. |
| `ArrayStack` | `getInfoTumpukan()` | O(n) | Iterasi mundur dari `top` ke `0` untuk tampilan atas ke bawah. |

---

## Catatan Teknis & Format Input

* **Format Tanggal (`yyyymmdd`):** Disimpan sebagai `int` (nilai awal default `20261128`) sehingga perbandingan kronologis cukup memakai operator `<` dan `<=`.
* **Aturan Kedaluwarsa:** Barang dianggap kedaluwarsa hanya jika `tglKedaluwarsa < tanggalHariIni`. Barang yang tanggal kedaluwarsanya sama dengan `tanggalHariIni` tetap dianggap layak pada hari tersebut.
* **Penanganan Tanggal Sama (FIFO):** Pada `insertSorted()`, kondisi `cur.next.data.tglKedaluwarsa <= b.tglKedaluwarsa` menempatkan batch yang masuk lebih awal tetap berada di depan.
* **Short-Circuit Evaluation (`&&`):** Syarat `head != null` (pada `removeExpired()`) dan `cur.next != null` (pada `insertSorted()`) ditulis di sisi kiri agar terhindar dari `NullPointerException`.
* **Indeks Tumpukan Kosong (`top = -1`):** Karena indeks array di Java dimulai dari `0`, kondisi kosong ditandai `-1` agar elemen pertama tersimpan tepat di `data[0]`.
* **Validasi Input:** Spasi berlebih dibersihkan dengan `.trim()`. Kode/nama tidak boleh kosong, `jumlah > 0`, `berat > 0`, dan input numerik (tanggal, jumlah, berat) diamankan menggunakan blok `try-catch (NumberFormatException)`.
* **Format Teks `toString()`:**
  * `BatchPangan`: `kode | nama | Stok: jumlah | Exp: tglKedaluwarsa`
  * `BarangTumpuk`: `kode | nama | Berat: berat kg`

---

## Cara Menjalankan Program

### Persyaratan
* **JDK (Java Development Kit)** sudah terpasang dan dapat diakses melalui terminal (`javac` dan `java`).

### Melalui Terminal / Command Prompt
Pastikan keenam file berada di dalam folder bernama `Project`, lalu jalankan perintah berikut dari folder induknya:

```bash
javac Project/*.java
java Project.main2
```

### Melalui IDE
Buka folder proyek di IDE Java (seperti NetBeans, IntelliJ IDEA, atau VS Code), pastikan seluruh 6 file berada dalam satu folder package `Project`, lalu jalankan file `main2.java`.
