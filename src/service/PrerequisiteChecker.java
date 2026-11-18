package service;

import datastructure.GraphNode;
import datastructure.MyLinkedList;
import model.Mahasiswa;

public class PrerequisiteChecker {

    public MyLinkedList<String> cariPrasyaratBelumLulus(GraphNode node, Mahasiswa mahasiswa) {
        MyLinkedList<String> unmetPrereqs = new MyLinkedList<String>();
        if (node == null || mahasiswa == null) {
            return unmetPrereqs;
        }
        MyLinkedList<GraphNode> visited = new MyLinkedList<GraphNode>();
        visited.add(node);
        telusuriPrasyarat(node, mahasiswa, unmetPrereqs, visited);
        return unmetPrereqs;
    }

    public MyLinkedList<String> cariMKWajibBelumLulus(MyLinkedList<GraphNode> allNodes, GraphNode targetNode,
            Mahasiswa mahasiswa) {
        MyLinkedList<String> unmetCourses = new MyLinkedList<String>();
        if (allNodes == null || targetNode == null || targetNode.getMataKuliah() == null || mahasiswa == null) {
            return unmetCourses;
        }

        String targetKode = targetNode.getMataKuliah().getKode();
        for (int i = 0; i < allNodes.size(); i++) {
            GraphNode node = allNodes.get(i);
            if (node == null || node.getMataKuliah() == null) {
                continue;
            }

            String kode = node.getMataKuliah().getKode();
            if (kode == null || kode.equalsIgnoreCase(targetKode)) {
                continue;
            }

            if (!mahasiswa.isLulus(kode) && !unmetCourses.contains(kode)) {
                unmetCourses.add(kode);
            }
        }

        return unmetCourses;
    }

    private void telusuriPrasyarat(GraphNode currentNode, Mahasiswa mahasiswa, MyLinkedList<String> unmetList,
            MyLinkedList<GraphNode> visited) {
        MyLinkedList<GraphNode> prereqs = currentNode.getPrerequisites();
        for (int i = 0; i < prereqs.size(); i++) {
            GraphNode prereqNode = prereqs.get(i);
            if (prereqNode == null || prereqNode.getMataKuliah() == null) {
                continue;
            }
            if (visited.contains(prereqNode)) {
                continue;
            }
            visited.add(prereqNode);

            String kode = prereqNode.getMataKuliah().getKode();
            if (!mahasiswa.isLulus(kode)) {
                telusuriPrasyarat(prereqNode, mahasiswa, unmetList, visited);
                if (!unmetList.contains(kode)) {
                    unmetList.add(kode);
                }
            }
        }
    }
}
