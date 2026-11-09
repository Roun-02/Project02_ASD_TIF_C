package model;

import datastructure.MyLinkedList;

public class Mahasiswa {
    private String semesterTarget;
    private MyLinkedList<String> daftarMKLulus;

    public Mahasiswa(String semesterTarget, MyLinkedList<String> daftarMKLulus) {
        this.semesterTarget = semesterTarget;
        this.daftarMKLulus = daftarMKLulus;
    }

    public String getSemesterTarget() {
        return semesterTarget;
    }

    public MyLinkedList<String> getDaftarMKLulus() {
        return daftarMKLulus;
    }

    public boolean isLulus(String kodeMK) {
        return daftarMKLulus.contains(kodeMK);
    }
}
