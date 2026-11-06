package datastructure;

/**
 * Responsibility: Menyimpan satu entri pasangan Key-Value untuk MyHashMap buatan sendiri.
 * Menggunakan pointer `next` untuk menangani tabrakan hash (collision resolution)
 * dengan metode Separate Chaining.
 */
public class MapEntry<K, V> {
    // TODO: Definisikan key (K) dan value (V)
    public K key;
    public V value;

    // TODO: Definisikan pointer ke entri berikutnya jika terjadi collision pada bucket yang sama
    public MapEntry<K, V> next;

    public MapEntry(K key, V value) {
        // TODO: Inisialisasi atribut key, value, dan next = null
        this.key = key;
        this.value = value;
        this.next = null;
    }
}

