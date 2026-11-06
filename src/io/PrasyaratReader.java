package io;

import datastructure.PrerequisiteDAG;

/**
 * Responsibility: Membaca berkas `prasyarat.csv` dan membangun sisi berarah (edges) pada PrerequisiteDAG.
 * Format file: prasyarat;matakuliah (dipisahkan semicolon ';').
 */
public class PrasyaratReader {

    /**
     * TODO: Membaca file CSV prasyarat dan menambahkan relasi edge ke dalam graf DAG.
     * Algoritma:
     * 1. Buka file menggunakan BufferedReader dengan path filePath.
     * 2. Baca baris pertama (header: "prasyarat;matakuliah") lalu lewati (skip).
     * 3. Loop setiap baris hingga akhir file:
     *    a. Abaikan baris kosong.
     *    b. Split baris dengan delimiter semicolon: String[] parts = line.split(";");
     *    c. Ekstrak data:
     *       - String prasyarat = parts[0].trim();
     *       - String matakuliah = parts[1].trim();
     *    d. Panggil method graf: graph.addPrerequisiteEdge(prasyarat, matakuliah);
     * 4. Tutup reader.
     *
     * @param filePath path relatif atau absolut menuju prasyarat.csv
     * @param graph objek PrerequisiteDAG yang simpul-simpul MK-nya sudah terdaftar sebelumnya
     */
    public void bacaDanBangunRelasi(String filePath, PrerequisiteDAG graph) {
        // TODO: Implementasikan pembacaan berkas prasyarat.csv dan pembuatan edge di DAG
    }
}

