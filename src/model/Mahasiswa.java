package model;

import datastructure.MyLinkedList;

/**
 * Responsibility: Menyimpan data profil mahasiswa yang sedang dianalisis.
 * Kelas ini murni penampung data profil mahasiswa (semester target & daftar MK yang sudah lulus).
 */
public class Mahasiswa {
    // TODO: Definisikan atribut:
    // - semesterTarget : String (misal: "genap" atau "ganjil")
    // - daftarMKLulus : MyLinkedList<String> (berisi kumpulan kode mata kuliah yang sudah lulus)
    private String semesterTarget;
    private MyLinkedList<String> daftarMKLulus;

    /**
     * TODO: Konstruktor untuk inisialisasi semester target dan list MK yang telah lulus.
     */
    public Mahasiswa(String semesterTarget, MyLinkedList<String> daftarMKLulus) {
        // TODO: Inisialisasi field dengan parameter
        this.semesterTarget = semesterTarget;
        this.daftarMKLulus = daftarMKLulus;
    }

    // TODO: Getter untuk semesterTarget
    public String getSemesterTarget() {
        return semesterTarget;
    }

    // TODO: Getter untuk daftarMKLulus
    public MyLinkedList<String> getDaftarMKLulus() {
        return daftarMKLulus;
    }

    /**
     * TODO: Method bantuan untuk mengecek apakah mahasiswa sudah lulus suatu mata kuliah tertentu.
     * Algoritma:
     * - Manfaatkan method `daftarMKLulus.contains(kodeMK)`.
     * - Kembalikan true jika sudah lulus, false jika belum.
     */
    public boolean isLulus(String kodeMK) {
        // TODO: Implementasikan pengecekan kelulusan
        return false;
    }
}

