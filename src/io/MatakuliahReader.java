package io;

import model.MataKuliah;
import datastructure.MyLinkedList;

/**
 * Responsibility: Membaca berkas `matakuliah.csv` dan mem-parsing isinya menjadi list objek MataKuliah.
 * Format file: Kode;Nama;sks;semester;ganjil/genap (dipisahkan semicolon ';').
 */
public class MatakuliahReader {

    /**
     * TODO: Membaca file CSV matakuliah dan mengembalikan MyLinkedList<MataKuliah>.
     * Algoritma:
     * 1. Buat MyLinkedList<MataKuliah> listMK = new MyLinkedList<>();
     * 2. Buka file menggunakan BufferedReader atau Scanner dengan path filePath.
     * 3. Baca baris pertama (header: "Kode;Nama;sks;semester;ganjil/genap") lalu lewati (skip).
     * 4. Lakukan perulangan baca baris demi baris hingga akhir file:
     *    a. Abaikan jika baris kosong.
     *    b. Split baris dengan delimiter semicolon: String[] parts = line.split(";");
     *    c. Ekstrak data:
     *       - String kode = parts[0].trim();
     *       - String nama = parts[1].trim();
     *       - int sks = Integer.parseInt(parts[2].trim());
     *       - int semester = Integer.parseInt(parts[3].trim());
     *       - String term = parts[4].trim();
     *    d. Buat objek MataKuliah mk = new MataKuliah(kode, nama, sks, semester, term);
     *    e. Tambahkan ke list: listMK.add(mk);
     * 5. Tutup reader dan kembalikan listMK.
     *
     * @param filePath path relatif atau absolut menuju matakuliah.csv
     * @return MyLinkedList berisi kumpulan objek MataKuliah
     */
    public MyLinkedList<MataKuliah> bacaFile(String filePath) {
        // TODO: Implementasikan pembacaan dan parsing file matakuliah.csv
        return new MyLinkedList<MataKuliah>();
    }
}

