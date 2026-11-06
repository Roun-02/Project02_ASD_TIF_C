package model;

import datastructure.MyLinkedList;

/**
 * Responsibility: Menyimpan hasil evaluasi rekomendasi untuk satu mata kuliah.
 * Kelas ini memegang informasi apakah MK bisa diambil, dan jika belum bisa,
 * apa saja daftar kode MK prasyarat yang belum diselesaikan.
 */
public class HasilEvaluasiMK {
    // TODO: Definisikan atribut:
    // - mataKuliah : MataKuliah (objek mata kuliah yang dievaluasi)
    // - bisaDiambil : boolean (true jika semua prasyarat terpenuhi, false jika belum)
    // - prasyaratBelumLulus : MyLinkedList<String> (daftar kode MK prasyarat yang belum lulus)
    private MataKuliah mataKuliah;
    private boolean bisaDiambil;
    private MyLinkedList<String> prasyaratBelumLulus;

    /**
     * TODO: Konstruktor untuk menginisialisasi hasil evaluasi.
     */
    public HasilEvaluasiMK(MataKuliah mataKuliah, boolean bisaDiambil, MyLinkedList<String> prasyaratBelumLulus) {
        // TODO: Inisialisasi field
        this.mataKuliah = mataKuliah;
        this.bisaDiambil = bisaDiambil;
        this.prasyaratBelumLulus = prasyaratBelumLulus;
    }

    // TODO: Getter untuk mataKuliah
    public MataKuliah getMataKuliah() {
        return mataKuliah;
    }

    // TODO: Getter untuk bisaDiambil
    public boolean isBisaDiambil() {
        return bisaDiambil;
    }

    // TODO: Getter untuk prasyaratBelumLulus
    public MyLinkedList<String> getPrasyaratBelumLulus() {
        return prasyaratBelumLulus;
    }
}

