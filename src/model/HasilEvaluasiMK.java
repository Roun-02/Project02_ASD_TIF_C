package model;

import datastructure.StringList;

public class HasilEvaluasiMK {
    private MataKuliah mataKuliah;
    private boolean bisaDiambil;
    private StringList prasyaratBelumLulus;

    public HasilEvaluasiMK(MataKuliah mataKuliah, boolean bisaDiambil, StringList prasyaratBelumLulus) {
        this.mataKuliah = mataKuliah;
        this.bisaDiambil = bisaDiambil;
        this.prasyaratBelumLulus = (prasyaratBelumLulus != null) ? prasyaratBelumLulus : new StringList();
    }

    public MataKuliah getMataKuliah() {
        return mataKuliah;
    }

    public boolean isBisaDiambil() {
        return bisaDiambil;
    }

    public StringList getPrasyaratBelumLulus() {
        return prasyaratBelumLulus;
    }
}
