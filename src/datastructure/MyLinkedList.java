package datastructure;

/**
 * Responsibility: Mengelola struktur data linear dinamis (Singly Linked List) buatan sendiri.
 * CATATAN PENTING: DILARANG menggunakan java.util.LinkedList atau java.util.ArrayList.
 */
public class MyLinkedList<T> {
    // TODO: Definisikan pointer kepala (head) list
    private MyNode<T> head;

    // TODO: Definisikan variabel penampung jumlah elemen (size)
    private int size;

    public MyLinkedList() {
        // TODO: Inisialisasi head = null dan size = 0
        this.head = null;
        this.size = 0;
    }

    /**
     * TODO: Menambahkan elemen baru ke akhir linked list.
     * Algoritma:
     * 1. Buat node baru dengan MyNode(data).
     * 2. Jika head masih null, jadikan node baru sebagai head.
     * 3. Jika tidak, lakukan traversal dari head hingga node terakhir (current.next == null),
     *    lalu sambungkan current.next = newNode.
     * 4. Increment variabel size.
     */
    public void add(T data) {
        // TODO: Implementasikan logika penambahan elemen
    }

    /**
     * TODO: Mengambil data pada indeks tertentu (0-indexed).
     * Algoritma:
     * 1. Cek validitas index: jika index < 0 atau index >= size, lempar IndexOutOfBoundsException.
     * 2. Looping sebanyak index langkah dari head.
     * 3. Kembalikan data pada node tersebut.
     */
    public T get(int index) {
        // TODO: Implementasikan logika pengambilan elemen berdasarkan indeks
        return null;
    }

    /**
     * TODO: Mengecek apakah suatu data ada di dalam linked list.
     * Algoritma:
     * 1. Lakukan traversal dari head sampai akhir.
     * 2. Bandingkan current.data dengan target menggunakan .equals() (perhatikan kemungkinan null).
     * 3. Return true jika ditemukan, false jika sampai ujung tidak ditemukan.
     */
    public boolean contains(T data) {
        // TODO: Implementasikan logika pencarian elemen
        return false;
    }

    /**
     * TODO: Mengembalikan jumlah elemen dalam list.
     */
    public int size() {
        // TODO: Return variabel size
        return size;
    }

    /**
     * TODO: Mengecek apakah linked list kosong.
     */
    public boolean isEmpty() {
        // TODO: Return true jika size == 0 atau head == null
        return size == 0;
    }
}

