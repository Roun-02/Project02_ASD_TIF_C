package service;

import datastructure.GraphNode;
import datastructure.MyLinkedList;
import model.Mahasiswa;

/**
 * Responsibility: Menjalankan algoritma penelusuran DAG (Depth-First Search / Ancestor Traversal)
 * untuk melacak seluruh mata kuliah prasyarat (langsung maupun transitif/berantai)
 * yang BELUM diselesaikan oleh mahasiswa.
 */
public class PrerequisiteChecker {

    /**
     * TODO: Mengembalikan daftar kode mata kuliah prasyarat yang belum lulus untuk node tertentu.
     * Algoritma Traversal Graf (DFS Rekursif ke Hulu/Incoming Edges):
     * 1. Buat MyLinkedList<String> unmetPrereqs = new MyLinkedList<>();
     * 2. Panggil method rekursif pembantu: telusuriPrasyarat(node, mahasiswa, unmetPrereqs).
     * 3. Kembalikan unmetPrereqs.
     *
     * @param node simpul mata kuliah yang ingin dicek
     * @param mahasiswa data mahasiswa yang memuat daftar MK yang sudah lulus
     * @return MyLinkedList berisi kode-kode MK prasyarat yang belum lulus
     */
    public MyLinkedList<String> cariPrasyaratBelumLulus(GraphNode node, Mahasiswa mahasiswa) {
        // TODO: Implementasikan pencarian prasyarat yang belum lulus
        return new MyLinkedList<String>();
    }

    /**
     * TODO: Method rekursif pembantu untuk menelusuri rantai prasyarat dari hulu ke hilir.
     * Logika DFS Traversal:
     * 1. Ambil list incoming prerequisites: MyLinkedList<GraphNode> prereqs = currentNode.getPrerequisites();
     * 2. Untuk setiap prereqNode di dalam prereqs:
     *    a. Rekursif telusuri dulu prasyarat yang lebih tinggi (prereqNode):
     *       telusuriPrasyarat(prereqNode, mahasiswa, unmetList);
     *    b. Cek apakah mahasiswa BELUM lulus prereqNode ini:
     *       String kode = prereqNode.getMataKuliah().getKode();
     *       if (!mahasiswa.isLulus(kode) && !unmetList.contains(kode)) {
     *           unmetList.add(kode);
     *       }
     * Dengan cara ini, urutan alasan akan rapi dari simpul akar/hulu ke simpul anak (misal: "SO, IMK" sebelum "PAW").
     */
    private void telusuriPrasyarat(GraphNode currentNode, Mahasiswa mahasiswa, MyLinkedList<String> unmetList) {
        // TODO: Implementasikan penelusuran rekursif DAG
    }
}

