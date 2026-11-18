package model;

import datastructure.StringList;

public class Mahasiswa {
    private String semesterTarget;
    private StringList daftarMKLulus;

    public Mahasiswa(String semesterTarget, StringList daftarMKLulus) {
        this.semesterTarget = (semesterTarget != null) ? semesterTarget : "";
        this.daftarMKLulus = (daftarMKLulus != null) ? daftarMKLulus : new StringList();
    }

    public String getSemesterTarget() {
        return semesterTarget;
    }

    public StringList getDaftarMKLulus() {
        return daftarMKLulus;
    }

    public boolean isLulus(String kodeMK) {
        if (kodeMK == null || daftarMKLulus == null) {
            return false;
        }
        return daftarMKLulus.contains(kodeMK);
    }
}
