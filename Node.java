package Project; // Menyamakan package dengan file main2.java

public class Node {      // Deklarasi class Node sebagai elemen penyusun Linked List
    BatchPangan data;    // Menyimpan objek BatchPangan di dalam node ini
    Node next;           // Pointer/penunjuk yang mengarah ke node berikutnya dalam antrean

    // Constructor untuk membuat node baru berisi data batch pangan
    public Node(BatchPangan data) {
        this.data = data; // Menyimpan data barang pangan ke dalam node
        this.next = null; // Awal dibuat, node belum menunjuk ke node lain (null)
    }
}
