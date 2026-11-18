package datastructure;

import model.HasilEvaluasiMK;

public class HasilEvaluasiList {
    private HasilEvaluasiNode head;
    private int size;

    public HasilEvaluasiList() {
        this.head = null;
        this.size = 0;
    }

    public void add(HasilEvaluasiMK data) {
        HasilEvaluasiNode newNode = new HasilEvaluasiNode(data);
        if (head == null) {
            head = newNode;
        } else {
            HasilEvaluasiNode current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    public HasilEvaluasiMK get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        HasilEvaluasiNode current = head;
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

