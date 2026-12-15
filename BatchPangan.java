package Project;

/**
 *
 * @author ASUS
 */

public class BatchPangan { // Deklarasi class untuk menyimpan data satu batch barang pangan
    String kode;           // Menyimpan kode unik barang pangan (contoh: PGN-001)
    String nama;           // Menyimpan nama barang pangan (contoh: Beras 5kg)
    int jumlah;            // Menyimpan jumlah stok unit dalam batch tersebut
    int tglKedaluwarsa;    // Menyimpan tanggal kedaluwarsa dalam format angka yyyymmdd

    // Constructor untuk mengisi nilai awal saat objek BatchPangan baru dibuat
    public BatchPangan(String kode, String nama, int jumlah, int tglKedaluwarsa) {
        this.kode = kode;                     // Mengisi atribut kode dari parameter
        this.nama = nama;                     // Mengisi atribut nama dari parameter
        this.jumlah = jumlah;                 // Mengisi atribut jumlah dari parameter
        this.tglKedaluwarsa = tglKedaluwarsa; // Mengisi atribut tanggal kedaluwarsa dari parameter
    }

    // Method bawaan untuk mengubah data objek menjadi teks rapi saat ditampilkan
    @Override
    public String toString() {
        // Menggabungkan kode, nama, jumlah, dan tanggal kedaluwarsa dalam satu baris teks
        return kode + " | " + nama + " | Stok: " + jumlah + " | Exp: " + tglKedaluwarsa;
    }
}
