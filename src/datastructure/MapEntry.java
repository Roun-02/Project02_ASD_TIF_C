package datastructure;

public class MapEntry<K, V> {
    public K key;
    public V value;
    public MapEntry<K, V> next;

    public MapEntry(K key, V value) {
        this.key = key;
        this.value = value;
        this.next = null;
    }
}
