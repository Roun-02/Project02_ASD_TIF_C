package datastructure;

import model.MataKuliah;

/**
 * Responsibility: Mengelola struktur Directed Acyclic Graph (DAG) secara keseluruhan.
 * Bertanggung jawab mengorganisir simpul-simpul MK dan relasi ketergantungan antar mata kuliah.
 */
public class PrerequisiteDAG {
    // TODO: Definisikan struktur penyimpanan simpul:
    // Gunakan MyHashMap<String, GraphNode> di mana key = kodeMK (String) dan value = GraphNode.
    // Ini memungkinkan akses simpul dalam O(1).
    private MyHashMap<String, GraphNode> nodeMap;

    public PrerequisiteDAG() {
        // TODO: Inisialisasi nodeMap
        this.nodeMap = new MyHashMap<String, GraphNode>();
    }

    /**
     * TODO: Mendaftarkan mata kuliah baru ke dalam DAG.
     * Algoritma:
     * 1. Cek apakah kodeMK sudah terdaftar di nodeMap.
     * 2. Jika belum, bungkus MataKuliah ke dalam GraphNode baru: new GraphNode(mk).
     * 3. Masukkan ke nodeMap: nodeMap.put(mk.getKode(), node).
     */
    public void addCourse(MataKuliah mk) {
        // TODO: Implementasikan penambahan simpul mata kuliah
    }

    /**
     * TODO: Menambahkan sisi berarah (Directed Edge) prasyarat:
     * Relasi: kodePrasyarat -> kodeMK (Artinya: kodePrasyarat harus diselesaikan sebelum mengambil kodeMK).
     * Algoritma:
     * 1. Ambil GraphNode syaratNode = getNode(kodePrasyarat).
     * 2. Ambil GraphNode targetNode = getNode(kodeMK).
     * 3. Jika kedua node valid (tidak null):
     *    - targetNode.addPrerequisite(syaratNode)  -> incoming edge
     *    - syaratNode.addSuccessor(targetNode)     -> outgoing edge
     */
    public void addPrerequisiteEdge(String kodePrasyarat, String kodeMK) {
        // TODO: Implementasikan pembuatan sisi relasi prasyarat
    }

    /**
     * TODO: Mengambil GraphNode berdasarkan kode mata kuliah.
     * Memanfaatkan O(1) lookup dari nodeMap.
     */
    public GraphNode getNode(String kodeMK) {
        // TODO: Kembalikan nodeMap.get(kodeMK)
        return null;
    }

    /**
     * TODO: Mengambil seluruh simpul yang terdaftar di dalam graf.
     * Memanggil nodeMap.values() yang mengembalikan MyLinkedList<GraphNode>.
     */
    public MyLinkedList<GraphNode> getAllNodes() {
        // TODO: Kembalikan nodeMap.values()
        return new MyLinkedList<GraphNode>();
    }
}

