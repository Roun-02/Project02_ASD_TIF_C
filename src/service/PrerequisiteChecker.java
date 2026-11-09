package service;

import datastructure.GraphNode;
import datastructure.MyLinkedList;
import model.Mahasiswa;

public class PrerequisiteChecker {

    public MyLinkedList<String> cariPrasyaratBelumLulus(GraphNode node, Mahasiswa mahasiswa) {
        MyLinkedList<String> unmetPrereqs = new MyLinkedList<String>();
        telusuriPrasyarat(node, mahasiswa, unmetPrereqs);
        return unmetPrereqs;
    }

    private void telusuriPrasyarat(GraphNode currentNode, Mahasiswa mahasiswa, MyLinkedList<String> unmetList) {
        MyLinkedList<GraphNode> prereqs = currentNode.getPrerequisites();
        for (int i = 0; i < prereqs.size(); i++) {
            GraphNode prereqNode = prereqs.get(i);
            telusuriPrasyarat(prereqNode, mahasiswa, unmetList);

            String kode = prereqNode.getMataKuliah().getKode();
            if (!mahasiswa.isLulus(kode) && !unmetList.contains(kode)) {
                unmetList.add(kode);
            }
        }
    }
}
