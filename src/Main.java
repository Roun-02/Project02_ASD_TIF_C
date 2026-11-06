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

/**
 * Responsibility: Sebagai Entry Point aplikasi (Main Runner).
 * Bertugas mengoordinasikan eksekusi program:
 * 1. Menentukan path file input (matakuliah.csv, prasyarat.csv, mhs_xx.txt).
 * 2. Menginstansiasi dan memanggil Reader untuk memuat data ke dalam struktur data DAG.
 * 3. Menjalankan RekomendasiService untuk mengevaluasi rekomendasi.
 * 4. Memanggil OutputFormatter untuk mencetak hasil akhir ke layar.
 */
public class Main {
    public static void main(String[] args) {
        // TODO: 1. Tentukan path file input yang akan digunakan
        // String mkFilePath = "assets/matakuliah.csv";
        // String prasyaratFilePath = "assets/prasyarat.csv";
        // String mhsFilePath = (args.length > 0) ? args[0] : "assets/mhs_01.txt";

        // TODO: 2. Inisialisasi struktur data DAG
        // PrerequisiteDAG graph = new PrerequisiteDAG();

        // TODO: 3. Baca berkas matakuliah.csv dan daftarkan semua mata kuliah ke dalam DAG
        // MatakuliahReader mkReader = new MatakuliahReader();
        // MyLinkedList<MataKuliah> daftarMK = mkReader.bacaFile(mkFilePath);
        // for (int i = 0; i < daftarMK.size(); i++) {
        //     graph.addCourse(daftarMK.get(i));
        // }

        // TODO: 4. Baca berkas prasyarat.csv dan bangun relasi sisi berarah (edge) pada DAG
        // PrasyaratReader prasyaratReader = new PrasyaratReader();
        // prasyaratReader.bacaDanBangunRelasi(prasyaratFilePath, graph);

        // TODO: 5. Baca berkas mhs_xx.txt untuk mendapatkan data profil mahasiswa
        // MahasiswaReader mhsReader = new MahasiswaReader();
        // Mahasiswa mhs = mhsReader.bacaFile(mhsFilePath);

        // TODO: 6. Jalankan evaluasi rekomendasi menggunakan Service
        // PrerequisiteChecker checker = new PrerequisiteChecker();
        // RekomendasiService service = new RekomendasiService(graph, checker);
        // MyLinkedList<HasilEvaluasiMK> hasil = service.evaluasi(mhs);

        // TODO: 7. Cetak hasil rekomendasi sesuai format standar
        // OutputFormatter formatter = new OutputFormatter();
        // formatter.cetakHasil(hasil);

    }
}
