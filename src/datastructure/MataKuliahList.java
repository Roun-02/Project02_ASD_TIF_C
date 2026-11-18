package datastructure;

import model.MataKuliah;

public class MataKuliahList {
    private MataKuliahNode head;
    private int size;

    public MataKuliahList() {
        this.head = null;
        this.size = 0;
    }

    public void add(MataKuliah data) {
        MataKuliahNode newNode = new MataKuliahNode(data);
        if (head == null) {
            head = newNode;
        } else {
            MataKuliahNode current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    public MataKuliah get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        MataKuliahNode current = head;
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

