package datastructure;

public class MyHashMap<K, V> {
    private MapEntry<K, V>[] buckets;
    private int capacity;
    private int size;

    @SuppressWarnings("unchecked")
    public MyHashMap() {
        this.capacity = 128;
        this.buckets = (MapEntry<K, V>[]) new MapEntry[capacity];
        this.size = 0;
    }

    private int getBucketIndex(K key) {
        if (key == null) {
            return 0;
        }
        return Math.abs(key.hashCode()) % capacity;
    }

    public void put(K key, V value) {
        if (key == null) {
            return;
        }

        int index = getBucketIndex(key);
        MapEntry<K, V> current = buckets[index];

        while (current != null) {
            if (current.key.equals(key)) {
                current.value = value;
                return;
            }
            current = current.next;
        }

        MapEntry<K, V> newEntry = new MapEntry<>(key, value);
        newEntry.next = buckets[index];
        buckets[index] = newEntry;
        size++;
    }

    public V get(K key) {
        if (key == null) {
            return null;
        }

        int index = getBucketIndex(key);
        MapEntry<K, V> current = buckets[index];

        while (current != null) {
            if (current.key.equals(key)) {
                return current.value;
            }
            current = current.next;
        }

        return null;
    }

    public boolean containsKey(K key) {
        return get(key) != null;
    }

    public MyLinkedList<V> values() {
        MyLinkedList<V> list = new MyLinkedList<>();

        for (int i = 0; i < capacity; i++) {
            MapEntry<K, V> current = buckets[i];
            while (current != null) {
                list.add(current.value);
                current = current.next;
            }
        }

        return list;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}
