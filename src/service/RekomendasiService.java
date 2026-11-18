package service;

import datastructure.GraphNode;
import datastructure.MyLinkedList;
import datastructure.PrerequisiteDAG;
import model.HasilEvaluasiMK;
import model.Mahasiswa;
import model.MataKuliah;

public class RekomendasiService {
    private PrerequisiteDAG graph;
    private PrerequisiteChecker checker;

    public RekomendasiService(PrerequisiteDAG graph, PrerequisiteChecker checker) {
        this.graph = graph;
        this.checker = checker;
    }

    public MyLinkedList<HasilEvaluasiMK> evaluasi(Mahasiswa mahasiswa) {
        MyLinkedList<HasilEvaluasiMK> hasilList = new MyLinkedList<HasilEvaluasiMK>();
        if (mahasiswa == null || graph == null || checker == null) {
            return hasilList;
        }

        String semesterTarget = mahasiswa.getSemesterTarget();
        MyLinkedList<GraphNode> allNodes = graph.getAllNodes();

        for (int i = 0; i < allNodes.size(); i++) {
            GraphNode node = allNodes.get(i);
            if (node == null || node.getMataKuliah() == null) {
                continue;
            }

            MataKuliah mk = node.getMataKuliah();
            String term = mk.getTerm();
            boolean tersedia = term != null
                    && (term.equalsIgnoreCase("Keduanya") || term.equalsIgnoreCase(semesterTarget));

            if (!tersedia) {
                continue;
            }

            if (mahasiswa.isLulus(mk.getKode())) {
                continue;
            }

            MyLinkedList<String> unmetPrereqs;
            if (isSkripsi(mk)) {
                unmetPrereqs = checker.cariMKWajibBelumLulus(allNodes, node, mahasiswa);
            } else {
                unmetPrereqs = checker.cariPrasyaratBelumLulus(node, mahasiswa);
            }

            boolean bisaDiambil = unmetPrereqs.isEmpty();
            HasilEvaluasiMK hasil = new HasilEvaluasiMK(mk, bisaDiambil, unmetPrereqs);
            hasilList.add(hasil);
        }

        return hasilList;
    }

    private boolean isSkripsi(MataKuliah mk) {
        if (mk == null) {
            return false;
        }
        String kode = mk.getKode();
        String nama = mk.getNama();
        return (kode != null && kode.equalsIgnoreCase("SKR"))
                || (nama != null && nama.equalsIgnoreCase("Skripsi"));
    }
}
