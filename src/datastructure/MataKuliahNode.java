package datastructure;

import model.MataKuliah;

public class MataKuliahNode {
    public MataKuliah data;
    public MataKuliahNode next;

    public MataKuliahNode(MataKuliah data) {
        this.data = data;
        this.next = null;
    }
}

