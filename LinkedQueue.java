package Project; // Menyamakan package dengan file main2.java

public class LinkedQueue {      // Deklarasi class struktur data Sorted Linked List Queue
    private Node head = null;   // Pointer penunjuk elemen terdepan (kedaluwarsa paling dekat)

    // Method untuk mengecek apakah antrean stok pangan sedang kosong
    public boolean isEmpty() {
        return head == null;    // Mengembalikan true jika head bernilai null (kosong)
    }

    // Method untuk menyisipkan batch baru secara otomatis terurut berdasarkan tanggal kedaluwarsa (FEFO)
    public void insertSorted(BatchPangan b) {
        Node baru = new Node(b); // Membungkus objek BatchPangan baru ke dalam Node

        // Kasus 1: Jika antrean kosong ATAU batch baru kedaluwarsanya lebih cepat dari head
        if (head == null || b.tglKedaluwarsa < head.data.tglKedaluwarsa) {
            baru.next = head;    // Node baru menunjuk ke head lama
            head = baru;         // Node baru resmi menjadi head (posisi paling depan)
            return;              // Keluar dari method karena penyisipan selesai
        }

        // Kasus 2: Mencari posisi sisip di tengah atau di akhir antrean
        Node cur = head;         // Membuat pointer bantu 'cur' mulai dari head
        // Geser 'cur' selama node berikutnya ada DAN tanggalnya <= batch baru
        // Tanda '<=' memastikan jika tanggal sama, batch yang masuk lebih dulu tetap di depan (FIFO)
        while (cur.next != null && cur.next.data.tglKedaluwarsa <= b.tglKedaluwarsa) {
            cur = cur.next;      // Pindahkan pointer 'cur' maju satu langkah
        }

        baru.next = cur.next;    // Hubungkan node baru ke node setelah 'cur'
        cur.next = baru;         // Hubungkan 'cur' ke node baru sehingga tersisip di tengah/akhir
    }

    // Method untuk mengeluarkan batch paling depan (kedaluwarsa terdekat) - Kompleksitas O(1)
    public BatchPangan dequeue() {
        if (isEmpty()) {         // Cek apakah antrean kosong
            return null;         // Jika kosong, kembalikan null
        }
        BatchPangan keluar = head.data; // Simpan data dari node paling depan (head)
        head = head.next;               // Geser head ke node berikutnya (node lama terlepas)
        return keluar;                  // Kembalikan data batch yang dikeluarkan
    }

    // Method untuk melihat batch paling depan tanpa mengeluarkannya dari antrean
    public BatchPangan peek() {
        if (isEmpty()) {         // Cek apakah antrean kosong
            return null;         // Jika kosong, kembalikan null
        }
        return head.data;        // Kembalikan data pada posisi head
    }

    // Method untuk membuang semua batch yang tanggal kedaluwarsanya sudah lewat dari tanggalHariIni
    public int removeExpired(int tanggalHariIni) {
        int jumlahDibuang = 0;   // Variabel penghitung berapa banyak batch yang dibuang

        // Selama antrean tidak kosong DAN tanggal kedaluwarsa head < tanggalHariIni
        while (head != null && head.data.tglKedaluwarsa < tanggalHariIni) {
            head = head.next;    // Hapus head dengan menggeser pointer ke node berikutnya
            jumlahDibuang++;     // Tambah hitungan batch yang dibuang
        }
        // Perulangan otomatis berhenti saat bertemu batch yang belum kedaluwarsa karena list sudah terurut
        return jumlahDibuang;    // Kembalikan total batch kedaluwarsa yang berhasil dibuang
    }

    // Method untuk menghitung total batch yang ada di dalam antrean saat ini
    public int size() {
        int hitung = 0;          // Variabel penghitung jumlah node
        Node cur = head;         // Mulai penelusuran dari head
        while (cur != null) {    // Ulangi selama belum mencapai akhir list (null)
            hitung++;            // Tambah hitungan 1 untuk setiap node
            cur = cur.next;      // Pindah ke node berikutnya
        }
        return hitung;           // Kembalikan total jumlah batch
    }

    // Method pengganti display() konsol: menyusun daftar stok menjadi String siap tampil di GUI
    public String getInfoStok() {
        if (isEmpty()) {                                 // Cek jika stok pangan kosong
            return "(Stok barang pangan kosong)\n";      // Kembalikan pesan kosong
        }
        String hasil = "";                               // Variabel penampung teks daftar stok
        Node cur = head;                                 // Mulai penelusuran dari head
        int nomor = 1;                                   // Nomor urut tampilan
        while (cur != null) {                            // Telusuri semua node dalam antrean
            hasil += nomor + ". " + cur.data.toString() + "\n"; // Tambahkan baris info batch ke teks
            cur = cur.next;                              // Pindah ke node berikutnya
            nomor++;                                     // Naikkan nomor urut
        }
        return hasil;                                    // Kembalikan seluruh teks daftar stok pangan
    }
}
