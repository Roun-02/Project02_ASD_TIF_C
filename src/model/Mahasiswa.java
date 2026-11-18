package model;

import datastructure.MyLinkedList;

public class Mahasiswa {
    private String semesterTarget;
    private MyLinkedList<String> daftarMKLulus;

    public Mahasiswa(String semesterTarget, MyLinkedList<String> daftarMKLulus) {
        this.semesterTarget = (semesterTarget != null) ? semesterTarget : "";
        this.daftarMKLulus = (daftarMKLulus != null) ? daftarMKLulus : new MyLinkedList<String>();
    }

    public String getSemesterTarget() {
        return semesterTarget;
    }

    public MyLinkedList<String> getDaftarMKLulus() {
        return daftarMKLulus;
    }

    public boolean isLulus(String kodeMK) {
        if (kodeMK == null || daftarMKLulus == null) {
            return false;
        }
        return daftarMKLulus.contains(kodeMK);
    }
}
