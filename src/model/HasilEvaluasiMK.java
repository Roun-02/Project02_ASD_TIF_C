package model;

import datastructure.MyLinkedList;

public class HasilEvaluasiMK {
    private MataKuliah mataKuliah;
    private boolean bisaDiambil;
    private MyLinkedList<String> prasyaratBelumLulus;

    public HasilEvaluasiMK(MataKuliah mataKuliah, boolean bisaDiambil, MyLinkedList<String> prasyaratBelumLulus) {
        this.mataKuliah = mataKuliah;
        this.bisaDiambil = bisaDiambil;
        this.prasyaratBelumLulus = (prasyaratBelumLulus != null) ? prasyaratBelumLulus : new MyLinkedList<String>();
    }

    public MataKuliah getMataKuliah() {
        return mataKuliah;
    }

    public boolean isBisaDiambil() {
        return bisaDiambil;
    }

    public MyLinkedList<String> getPrasyaratBelumLulus() {
        return prasyaratBelumLulus;
    }
}
