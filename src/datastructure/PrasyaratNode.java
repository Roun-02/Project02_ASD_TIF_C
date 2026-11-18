package datastructure;

import model.Prasyarat;

public class PrasyaratNode {
    public Prasyarat data;
    public PrasyaratNode next;

    public PrasyaratNode(Prasyarat data) {
        this.data = data;
        this.next = null;
    }
}

