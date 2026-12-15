package Project; // Menyamakan package dengan file main2.java

public class BarangTumpuk { // Deklarasi class untuk menyimpan data satu barang tumpuk
    String kode;            // Menyimpan kode unik barang tumpuk (contoh: BT-001)
    String nama;            // Menyimpan nama barang tumpuk (contoh: Karung Semen)
    double berat;           // Menyimpan berat barang dalam satuan kilogram (kg)

    // Constructor untuk mengisi data awal objek BarangTumpuk
    public BarangTumpuk(String kode, String nama, double berat) {
        this.kode = kode;   // Mengisi atribut kode dari parameter
        this.nama = nama;   // Mengisi atribut nama dari parameter
        this.berat = berat; // Mengisi atribut berat dari parameter
    }

    // Method bawaan untuk mengubah data objek menjadi teks rapi saat ditampilkan
    @Override
    public String toString() {
        // Menggabungkan kode, nama, dan berat barang dalam satu baris teks
        return kode + " | " + nama + " | Berat: " + berat + " kg";
    }
}