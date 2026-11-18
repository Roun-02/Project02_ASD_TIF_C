package service;

import datastructure.HasilEvaluasiList;
import datastructure.MataKuliahList;
import datastructure.PrasyaratList;
import datastructure.StringList;
import model.HasilEvaluasiMK;
import model.Mahasiswa;
import model.MataKuliah;

public class RekomendasiService {
    private MataKuliahList daftarMK;
    private PrasyaratList daftarPrasyarat;
    private PrasyaratChecker checker;

    public RekomendasiService(MataKuliahList daftarMK, PrasyaratList daftarPrasyarat, PrasyaratChecker checker) {
        this.daftarMK = daftarMK;
        this.daftarPrasyarat = daftarPrasyarat;
        this.checker = checker;
    }

    public HasilEvaluasiList evaluasi(Mahasiswa mahasiswa) {
        HasilEvaluasiList hasilList = new HasilEvaluasiList();
        if (mahasiswa == null || daftarMK == null || daftarPrasyarat == null || checker == null) {
            return hasilList;
        }

        String semesterTarget = mahasiswa.getSemesterTarget();

        for (int i = 0; i < daftarMK.size(); i++) {
            MataKuliah mk = daftarMK.get(i);
            if (mk == null) {
                continue;
            }

            String term = mk.getTerm();
            boolean tersedia = term != null
                    && (term.equalsIgnoreCase("Keduanya") || term.equalsIgnoreCase(semesterTarget));

            if (!tersedia) {
                continue;
            }

            if (mahasiswa.isLulus(mk.getKode())) {
                continue;
            }

            StringList unmetPrereqs;
            if (isSkripsi(mk)) {
                unmetPrereqs = checker.cariMKWajibBelumLulus(daftarMK, mk.getKode(), mahasiswa);
            } else {
                unmetPrereqs = checker.cariPrasyaratBelumLulus(mk.getKode(), daftarPrasyarat, mahasiswa);
            }

            boolean bisaDiambil = unmetPrereqs.isEmpty();
            hasilList.add(new HasilEvaluasiMK(mk, bisaDiambil, unmetPrereqs));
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

