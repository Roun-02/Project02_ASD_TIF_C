package io;

import model.HasilEvaluasiMK;
import datastructure.MyLinkedList;

/**
 * Responsibility: Memformat dan mencetak hasil evaluasi rekomendasi ke layar konsol
 * sesuai format persis yang diminta pada dokumen Instruksi.pdf.
 */
public class OutputFormatter {

    /**
     * TODO: Mencetak daftar MK yang bisa diambil dan yang belum bisa diambil.
     * Format sesuai contoh PDF:
     *
     * Daftar MK yang bisa diambil:
     * 1. SO     Sistem Operasi       5 SKS
     * 2. AL     Aljabar Linear       2 SKS
     * ...
     *
     * Daftar MK yang belum bisa diambil semester depan:
     * PAW: belum lulus SO, IMK
     * DAA: belum lulus, ASD
     * KI: belum lulus SO, JK
     * KALJ: belum lulus AL, KA
     *
     * Algoritma:
     * 1. Cetak header: "Daftar MK yang bisa diambil:"
     * 2. Loop semua elemen hasilEvaluasi:
     *    - Jika item.isBisaDiambil() == true:
     *      Cetak dengan penomoran urut (1, 2, ...), kode MK, nama MK, dan SKS.
     * 3. Beri baris baru.
     * 4. Cetak header: "Daftar MK yang belum bisa diambil semester depan:"
     * 5. Loop semua elemen hasilEvaluasi:
     *    - Jika item.isBisaDiambil() == false:
     *      Ambil list alasan item.getPrasyaratBelumLulus().
     *      Format menjadi: "KODE_MK: belum lulus KODE1, KODE2, ..."
     *      Cetak ke konsol.
     *
     * @param hasilEvaluasi list seluruh hasil evaluasi mata kuliah
     */
    public void cetakHasil(MyLinkedList<HasilEvaluasiMK> hasilEvaluasi) {
        // TODO: Implementasikan pemformatan dan pencetakan hasil output ke konsol
    }
}

