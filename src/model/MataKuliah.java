package model;

public class MataKuliah {
    private String kode;
    private String nama;
    private int sks;
    private int semester;
    private String term;

    public MataKuliah(String kode, String nama, int sks, int semester, String term) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
        this.semester = semester;
        this.term = term;
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public int getSks() {
        return sks;
    }

    public int getSemester() {
        return semester;
    }

    public String getTerm() {
        return term;
    }

    @Override
    public String toString() {
        return kode + " " + nama + " " + sks + " SKS";
    }
}

