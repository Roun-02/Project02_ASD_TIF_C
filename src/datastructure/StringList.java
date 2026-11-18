package datastructure;

public class StringList {
    private StringNode head;
    private int size;

    public StringList() {
        this.head = null;
        this.size = 0;
    }

    public void add(String data) {
        StringNode newNode = new StringNode(data);
        if (head == null) {
            head = newNode;
        } else {
            StringNode current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    public String get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        StringNode current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    public boolean contains(String data) {
        StringNode current = head;
        while (current != null) {
            if (current.data == null ? data == null : current.data.equals(data)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0 || head == null;
    }
}

