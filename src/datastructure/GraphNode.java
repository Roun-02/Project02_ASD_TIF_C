package datastructure;

import model.MataKuliah;

public class GraphNode {
    private MataKuliah mataKuliah;
    private MyLinkedList<GraphNode> prerequisites;
    private MyLinkedList<GraphNode> successors;

    public GraphNode(MataKuliah mataKuliah) {
        this.mataKuliah = mataKuliah;
        this.prerequisites = new MyLinkedList<GraphNode>();
        this.successors = new MyLinkedList<GraphNode>();
    }

    public void addPrerequisite(GraphNode node) {
        if (node == null || node == this) {
            return;
        }
        if (!prerequisites.contains(node)) {
            prerequisites.add(node);
        }
    }

    public void addSuccessor(GraphNode node) {
        if (node == null || node == this) {
            return;
        }
        if (!successors.contains(node)) {
            successors.add(node);
        }
    }

    public MataKuliah getMataKuliah() {
        return mataKuliah;
    }

    public MyLinkedList<GraphNode> getPrerequisites() {
        return prerequisites;
    }

    public MyLinkedList<GraphNode> getSuccessors() {
        return successors;
    }
}
