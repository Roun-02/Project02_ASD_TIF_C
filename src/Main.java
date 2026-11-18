import datastructure.HasilEvaluasiList;
import datastructure.MataKuliahList;
import datastructure.PrasyaratList;
import io.MahasiswaReader;
import io.MatakuliahReader;
import io.OutputFormatter;
import io.PrasyaratReader;
import model.Mahasiswa;
import service.PrasyaratChecker;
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

        MatakuliahReader mkReader = new MatakuliahReader();
        MataKuliahList daftarMK = mkReader.bacaFile(mkFilePath);

        PrasyaratReader prasyaratReader = new PrasyaratReader();
        PrasyaratList daftarPrasyarat = prasyaratReader.bacaFile(prasyaratFilePath);

        MahasiswaReader mhsReader = new MahasiswaReader();
        Mahasiswa mhs = mhsReader.bacaFile(mhsFilePath);

        PrasyaratChecker checker = new PrasyaratChecker();
        RekomendasiService service = new RekomendasiService(daftarMK, daftarPrasyarat, checker);
        HasilEvaluasiList hasil = service.evaluasi(mhs);

        OutputFormatter formatter = new OutputFormatter();
        formatter.cetakHasil(hasil);
    }
}

