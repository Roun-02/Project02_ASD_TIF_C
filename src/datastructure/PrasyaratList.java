package datastructure;

import model.Prasyarat;

public class PrasyaratList {
    private PrasyaratNode head;
    private int size;

    public PrasyaratList() {
        this.head = null;
        this.size = 0;
    }

    public void add(Prasyarat data) {
        PrasyaratNode newNode = new PrasyaratNode(data);
        if (head == null) {
            head = newNode;
        } else {
            PrasyaratNode current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    public Prasyarat get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        PrasyaratNode current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0 || head == null;
    }
}

