package service;

import datastructure.GraphNode;
import datastructure.MyLinkedList;
import datastructure.PrerequisiteDAG;
import model.HasilEvaluasiMK;
import model.Mahasiswa;
import model.MataKuliah;

/**
 * Responsibility: Mengorkestrasi aturan bisnis rekomendasi:
 * 1. Memfilter mata kuliah yang ditawarkan pada semester target (Ganjil, Genap, atau Keduanya).
 * 2. Mengabaikan mata kuliah yang SUDAH pernah lulus.
 * 3. Menggunakan PrerequisiteChecker untuk menentukan apakah sisa MK tersebut eligible.
 * 4. Membungkus hasilnya ke dalam kumpulan HasilEvaluasiMK.
 */
public class RekomendasiService {
    // TODO: Definisikan dependensi:
    // - graph : PrerequisiteDAG
    // - checker : PrerequisiteChecker
    private PrerequisiteDAG graph;
    private PrerequisiteChecker checker;

    /**
     * TODO: Konstruktor dengan Dependency Injection.
     */
    public RekomendasiService(PrerequisiteDAG graph, PrerequisiteChecker checker) {
        // TODO: Inisialisasi field
        this.graph = graph;
        this.checker = checker;
    }

    /**
     * TODO: Mengevaluasi seluruh mata kuliah di dalam graf untuk seorang mahasiswa.
     * Algoritma:
     * 1. Buat MyLinkedList<HasilEvaluasiMK> hasilList = new MyLinkedList<>();
     * 2. Dapatkan seluruh simpul graf: MyLinkedList<GraphNode> allNodes = graph.getAllNodes();
     * 3. Loop setiap node di allNodes:
     *    a. Ambil MataKuliah mk = node.getMataKuliah();
     *    b. Cek ketersediaan semester:
     *       - Apakah semesterTarget mahasiswa ("ganjil" / "genap") cocok dengan term MK?
     *       - MK cocok jika term-nya "Keduanya" ATAU sama dengan semesterTarget (case-insensitive).
     *       - Jika tidak cocok, LEWATI (continue).
     *    c. Cek apakah mahasiswa SUDAH LULUS mata kuliah ini:
     *       - if (mahasiswa.isLulus(mk.getKode())) -> LEWATI (continue), karena yang sudah lulus tidak diambil lagi!
     *    d. Jika belum lulus dan ditawarkan di semester target:
     *       - Panggil checker: MyLinkedList<String> unmetPrereqs = checker.cariPrasyaratBelumLulus(node, mahasiswa);
     *       - Tentukan boolean bisaDiambil = unmetPrereqs.isEmpty();
     *       - Buat objek hasil: HasilEvaluasiMK hasil = new HasilEvaluasiMK(mk, bisaDiambil, unmetPrereqs);
     *       - Tambahkan ke hasilList: hasilList.add(hasil);
     * 4. Kembalikan hasilList.
     *
     * @param mahasiswa data mahasiswa yang memuat semester target dan riwayat kelulusan
     * @return MyLinkedList berisi seluruh hasil evaluasi MK
     */
    public MyLinkedList<HasilEvaluasiMK> evaluasi(Mahasiswa mahasiswa) {
        // TODO: Implementasikan alur evaluasi rekomendasi mata kuliah
        return new MyLinkedList<HasilEvaluasiMK>();
    }
}

