package Project; // Menyamakan package dengan file main2.java

public class ArrayStack {          // Deklarasi class struktur data Stack berbasis Array
    private BarangTumpuk[] data;   // Array untuk menyimpan elemen-elemen barang tumpuk
    private int top;               // Indeks penunjuk posisi barang paling atas pada tumpukan

    // Constructor untuk menentukan batas kapasitas maksimum tumpukan (misal: 4 tingkat)
    public ArrayStack(int kapasitas) {
        this.data = new BarangTumpuk[kapasitas]; // Membuat array sesuai kapasitas yang ditentukan
        this.top = -1;                           // Nilai -1 menandakan tumpukan awalnya kosong
    }

    // Method untuk mengecek apakah tumpukan sudah mencapai tinggi maksimum - Kompleksitas O(1)
    public boolean isFull() {
        return top == data.length - 1; // True jika indeks top sudah berada di slot array terakhir
    }

    // Method untuk mengecek apakah tumpukan sedang kosong - Kompleksitas O(1)
    public boolean isEmpty() {
        return top == -1;              // True jika indeks top masih bernilai -1
    }

    // Method untuk menaruh barang baru ke posisi paling atas tumpukan (LIFO) - Kompleksitas O(1)
    public boolean push(BarangTumpuk b) {
        if (isFull()) {                // Cek apakah tumpukan sudah penuh
            return false;              // Tolak barang baru dan kembalikan false
        }
        top++;                         // Naikkan posisi indeks teratas sebesar 1
        data[top] = b;                 // Simpan objek barang tumpuk di posisi indeks teratas
        return true;                   // Kembalikan true sebagai tanda barang berhasil ditumpuk
    }

    // Method untuk mengambil/mengeluarkan barang dari posisi paling atas - Kompleksitas O(1)
    public BarangTumpuk pop() {
        if (isEmpty()) {               // Cek apakah tumpukan kosong
            return null;               // Kembalikan null karena tidak ada barang yang bisa diambil
        }
        BarangTumpuk diambil = data[top]; // Ambil objek barang yang ada di posisi paling atas
        data[top] = null;                 // Kosongkan slot array bekas barang yang diambil
        top--;                            // Turunkan posisi indeks teratas sebesar 1
        return diambil;                   // Kembalikan barang yang baru saja diambil
    }

    // Method untuk melihat barang paling atas tanpa mengeluarkannya - Kompleksitas O(1)
    public BarangTumpuk peekTop() {
        if (isEmpty()) {               // Cek apakah tumpukan kosong
            return null;               // Kembalikan null jika kosong
        }
        return data[top];              // Kembalikan objek barang pada posisi top
    }

    // Method pengganti display() konsol: menyusun isi tumpukan dari ATAS ke BAWAH untuk GUI
    public String getInfoTumpukan() {
        if (isEmpty()) {                               // Cek jika tumpukan kosong
            return "(Tumpukan barang kosong)\n";       // Kembalikan pesan kosong
        }
        String hasil = "";                             // Variabel penampung teks isi tumpukan
        // Perulangan mundur dari indeks 'top' ke 0 agar tampilan sesuai tumpukan fisik (atas ke bawah)
        for (int i = top; i >= 0; i--) {
            String posisi = (i == top) ? " [TERATAS]" : ""; // Tandai elemen paling atas
            hasil += "Tingkat " + (i + 1) + ": " + data[i].toString() + posisi + "\n"; // Susun teks
        }
        return hasil;                                  // Kembalikan teks isi tumpukan lengkap
    }
}
