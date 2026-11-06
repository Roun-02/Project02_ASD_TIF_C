package datastructure;

/**
 * Responsibility: Menyediakan struktur data Hash Table kustom berbasis Separate Chaining
 * untuk pemetaan Key -> Value dengan kompleksitas pencarian rata-rata O(1).
 * CATATAN PENTING: DILARANG menggunakan java.util.HashMap, TreeMap, atau sejenisnya.
 */
public class MyHashMap<K, V> {
    // TODO: Definisikan array bucket bertipe MapEntry<K, V>[]
    private MapEntry<K, V>[] buckets;

    // TODO: Definisikan kapasitas default tabel (misal: 64 atau 128)
    private int capacity;

    // TODO: Definisikan jumlah pasangan key-value yang tersimpan (size)
    private int size;

    @SuppressWarnings("unchecked")
    public MyHashMap() {
        // TODO: Inisialisasi kapasitas (misal 64), array buckets, dan size = 0
        this.capacity = 64;
        this.buckets = (MapEntry<K, V>[]) new MapEntry[capacity];
        this.size = 0;
    }

    /**
     * TODO: Menghitung indeks bucket dari hash code key.
     * Rumus: Math.abs(key.hashCode()) % capacity
     */
    private int getBucketIndex(K key) {
        // TODO: Hitung index aman (hindari index negatif jika hashCode bernilai negatif)
        if (key == null) return 0;
        return Math.abs(key.hashCode()) % capacity;
    }

    /**
     * TODO: Menyimpan pasangan key-value ke dalam hash map.
     * Algoritma:
     * 1. Dapatkan index bucket menggunakan getBucketIndex(key).
     * 2. Telusuri linked list pada buckets[index]:
     *    - Jika key sudah ada (.equals), perbarui nilainya (value = newValue) dan return.
     * 3. Jika key belum ada, buat MapEntry baru di posisi head bucket tersebut (atau di tail).
     * 4. Increment size.
     */
    public void put(K key, V value) {
        // TODO: Implementasikan penambahan/pembaruan pasangan key-value
    }

    /**
     * TODO: Mengambil value berdasarkan key.
     * Algoritma:
     * 1. Dapatkan index bucket dari getBucketIndex(key).
     * 2. Telusuri linked list pada buckets[index].
     * 3. Jika ditemukan entry dengan key.equals(targetKey), kembalikan entry.value.
     * 4. Jika tidak ditemukan sampai akhir list, kembalikan null.
     */
    public V get(K key) {
        // TODO: Implementasikan pencarian value berdasarkan key
        return null;
    }

    /**
     * TODO: Mengecek apakah key tertentu ada di dalam hash map.
     * Algoritma:
     * - Cukup panggil get(key) != null (atau cek langsung traversal).
     */
    public boolean containsKey(K key) {
        // TODO: Implementasikan pengecekan keberadaan key
        return false;
    }

    /**
     * TODO: Mengumpulkan seluruh value yang ada di hash map ke dalam MyLinkedList<V>.
     * Berguna untuk melakukan iterasi ke semua simpul graf atau semua mata kuliah.
     * Algoritma:
     * 1. Buat MyLinkedList<V> list = new MyLinkedList<>();
     * 2. Loop setiap index bucket dari 0 s.d capacity - 1.
     * 3. Loop setiap node pada bucket tersebut, tambahkan entry.value ke dalam list.
     * 4. Kembalikan list tersebut.
     */
    public MyLinkedList<V> values() {
        // TODO: Implementasikan pengumpulan semua value
        return new MyLinkedList<V>();
    }

    /**
     * TODO: Mengembalikan jumlah data yang tersimpan.
     */
    public int size() {
        return size;
    }
}

