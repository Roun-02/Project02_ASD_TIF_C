package datastructure;

import model.MataKuliah;

public class PrerequisiteDAG {
    private MyHashMap<String, GraphNode> nodeMap;
    private MyLinkedList<GraphNode> nodeList;

    public PrerequisiteDAG() {
        this.nodeMap = new MyHashMap<String, GraphNode>();
        this.nodeList = new MyLinkedList<GraphNode>();
    }

    public void addCourse(MataKuliah mk) {
        if (mk == null || mk.getKode() == null) {
            return;
        }
        String kode = mk.getKode();
        if (!nodeMap.containsKey(kode)) {
            GraphNode node = new GraphNode(mk);
            nodeMap.put(kode, node);
            nodeList.add(node);
        }
    }

    public void addPrerequisiteEdge(String kodePrasyarat, String kodeMK) {
        GraphNode syaratNode = getNode(kodePrasyarat);
        GraphNode targetNode = getNode(kodeMK);
        if (syaratNode != null && targetNode != null) {
            targetNode.addPrerequisite(syaratNode);
            syaratNode.addSuccessor(targetNode);
        }
    }

    public GraphNode getNode(String kodeMK) {
        if (kodeMK == null) {
            return null;
        }
        return nodeMap.get(kodeMK);
    }

    public MyLinkedList<GraphNode> getAllNodes() {
        return nodeList;
    }
}
