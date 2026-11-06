package datastructure;

import model.MataKuliah;

/**
 * Responsibility: Merepresentasikan satu simpul (Vertex) di dalam Directed Acyclic Graph (DAG).
 * Menyimpan data mata kuliah serta daftar relasi sisi berarah (incoming & outgoing edges).
 */
public class GraphNode {
    // TODO: Definisikan atribut:
    // - mataKuliah : MataKuliah (data mata kuliah yang dinaungi simpul ini)
    // - prerequisites : MyLinkedList<GraphNode> (simpul prasyarat langsung / incoming edges: A -> B)
    // - successors : MyLinkedList<GraphNode> (simpul lanjutan / outgoing edges: B -> C)
    private MataKuliah mataKuliah;
    private MyLinkedList<GraphNode> prerequisites;
    private MyLinkedList<GraphNode> successors;

    /**
     * TODO: Konstruktor simpul graf.
     * Menginisialisasi mata kuliah dan membuat linked list kosong untuk prerequisites dan successors.
     */
    public GraphNode(MataKuliah mataKuliah) {
        // TODO: Inisialisasi field
        this.mataKuliah = mataKuliah;
        this.prerequisites = new MyLinkedList<GraphNode>();
        this.successors = new MyLinkedList<GraphNode>();
    }

    /**
     * TODO: Menambahkan simpul prasyarat ke dalam daftar prerequisites (incoming edge).
     * Contoh: Jika A adalah prasyarat untuk B, maka pada simpul B dipanggil b.addPrerequisite(a).
     */
    public void addPrerequisite(GraphNode node) {
        // TODO: Tambahkan node ke linked list prerequisites jika belum ada
    }

    /**
     * TODO: Menambahkan simpul lanjutan ke dalam daftar successors (outgoing edge).
     * Contoh: Jika A adalah prasyarat untuk B, maka pada simpul A dipanggil a.addSuccessor(b).
     */
    public void addSuccessor(GraphNode node) {
        // TODO: Tambahkan node ke linked list successors jika belum ada
    }

    // TODO: Getter untuk mataKuliah
    public MataKuliah getMataKuliah() {
        return mataKuliah;
    }

    // TODO: Getter untuk prerequisites (daftar syarat langsung)
    public MyLinkedList<GraphNode> getPrerequisites() {
        return prerequisites;
    }

    // TODO: Getter untuk successors (daftar MK lanjutan)
    public MyLinkedList<GraphNode> getSuccessors() {
        return successors;
    }
}

