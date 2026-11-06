package datastructure;

/**
 * Responsibility: Menyimpan satu simpul (Node) linear untuk linked list kustom.
 * Kelas ini generik agar bisa menampung tipe data apa pun (String, Objek, dll).
 */
public class MyNode<T> {
    // TODO: Definisikan data elemen yang disimpan di node ini
    public T data;

    // TODO: Definisikan pointer referensi ke node berikutnya (next)
    public MyNode<T> next;

    /**
     * TODO: Konstruktor untuk inisialisasi simpul dengan nilai awal
     * @param data nilai data yang akan disimpan pada simpul ini
     */
    public MyNode(T data) {
        // TODO: Isi inisialisasi atribut:
        // this.data = data;
        // this.next = null;
        this.data = data;
        this.next = null;
    }
}

