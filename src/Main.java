import datastructure.MyLinkedList;
import datastructure.PrerequisiteDAG;
import io.MahasiswaReader;
import io.MatakuliahReader;
import io.OutputFormatter;
import io.PrasyaratReader;
import model.HasilEvaluasiMK;
import model.Mahasiswa;
import model.MataKuliah;
import service.PrerequisiteChecker;
import service.RekomendasiService;

public class Main {
    public static void main(String[] args) {
        String mkFilePath = "assets/matakuliah.csv";
        String prasyaratFilePath = "assets/prasyarat.csv";
        String mhsFilePath = "assets/mhs_01.txt";

        if (args.length == 1) {
            mhsFilePath = args[0];
        } else if (args.length >= 3) {
            mkFilePath = args[0];
            prasyaratFilePath = args[1];
            mhsFilePath = args[2];
        }

        PrerequisiteDAG graph = new PrerequisiteDAG();

        MatakuliahReader mkReader = new MatakuliahReader();
        MyLinkedList<MataKuliah> daftarMK = mkReader.bacaFile(mkFilePath);
        for (int i = 0; i < daftarMK.size(); i++) {
            graph.addCourse(daftarMK.get(i));
        }

        PrasyaratReader prasyaratReader = new PrasyaratReader();
        prasyaratReader.bacaDanBangunRelasi(prasyaratFilePath, graph);

        MahasiswaReader mhsReader = new MahasiswaReader();
        Mahasiswa mhs = mhsReader.bacaFile(mhsFilePath);

        PrerequisiteChecker checker = new PrerequisiteChecker();
        RekomendasiService service = new RekomendasiService(graph, checker);
        MyLinkedList<HasilEvaluasiMK> hasil = service.evaluasi(mhs);

        OutputFormatter formatter = new OutputFormatter();
        formatter.cetakHasil(hasil);
    }
}
