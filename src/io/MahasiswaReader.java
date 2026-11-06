package io;

import model.Mahasiswa;
import datastructure.MyLinkedList;

/**
 * Responsibility: Membaca berkas teks data mahasiswa (`mhs_xx.txt`) dan membuat objek Mahasiswa.
 * Format file:
 * baris 1: semester_berikutnya=genap (atau ganjil)
 * baris 2: lulus=RPL,PDAS,PKK,AOK,... (dipisahkan koma ',')
 */
public class MahasiswaReader {

    /**
     * TODO: Membaca file data mahasiswa dan mengembalikan objek Mahasiswa.
     * Algoritma:
     * 1. Buka file menggunakan BufferedReader.
     * 2. Siapkan variabel:
     *    - String semesterTarget = "";
     *    - MyLinkedList<String> daftarMKLulus = new MyLinkedList<>();
     * 3. Loop baris:
     *    - Baris yang diawali "semester_berikutnya=":
     *      Ambil string setelah tanda '=' (misal: "genap" atau "ganjil"), lakukan .trim().toLowerCase().
     *    - Baris yang diawali "lulus=":
     *      Ambil substring setelah tanda '='.
     *      Split string tersebut dengan koma ','.
     *      Untuk setiap kode MK hasil split, tambahkan kode.trim() ke daftarMKLulus.add(kode).
     * 4. Tutup reader.
     * 5. Buat dan return: new Mahasiswa(semesterTarget, daftarMKLulus).
     *
     * @param filePath path relatif atau absolut menuju mhs_xx.txt
     * @return objek Mahasiswa yang sudah terisi profilnya
     */
    public Mahasiswa bacaFile(String filePath) {
        // TODO: Implementasikan pembacaan dan parsing file mhs_xx.txt
        return null;
    }
}

