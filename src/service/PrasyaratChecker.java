package service;

import datastructure.MataKuliahList;
import datastructure.PrasyaratList;
import datastructure.StringList;
import model.Mahasiswa;
import model.MataKuliah;
import model.Prasyarat;

public class PrasyaratChecker {

    public StringList cariPrasyaratBelumLulus(String kodeMK, PrasyaratList daftarPrasyarat, Mahasiswa mahasiswa) {
        StringList belumLulus = new StringList();
        if (kodeMK == null || daftarPrasyarat == null || mahasiswa == null) {
            return belumLulus;
        }
        StringList visited = new StringList();
        visited.add(kodeMK);
        telusuri(kodeMK, daftarPrasyarat, mahasiswa, belumLulus, visited);
        return belumLulus;
    }

    public StringList cariMKWajibBelumLulus(MataKuliahList daftarMK, String kodeSkripsi, Mahasiswa mahasiswa) {
        StringList belumLulus = new StringList();
        if (daftarMK == null || mahasiswa == null) {
            return belumLulus;
        }
        for (int i = 0; i < daftarMK.size(); i++) {
            MataKuliah mk = daftarMK.get(i);
            if (mk == null || mk.getKode() == null) {
                continue;
            }
            String kode = mk.getKode();
            if (kode.equalsIgnoreCase(kodeSkripsi)) {
                continue;
            }
            if (!mahasiswa.isLulus(kode) && !belumLulus.contains(kode)) {
                belumLulus.add(kode);
            }
        }
        return belumLulus;
    }

    private void telusuri(String kodeTarget, PrasyaratList daftarPrasyarat, Mahasiswa mahasiswa,
            StringList belumLulus, StringList visited) {
        for (int i = 0; i < daftarPrasyarat.size(); i++) {
            Prasyarat relasi = daftarPrasyarat.get(i);
            if (relasi == null || relasi.getKodeMK() == null || relasi.getKodePrasyarat() == null) {
                continue;
            }
            if (!relasi.getKodeMK().equalsIgnoreCase(kodeTarget)) {
                continue;
            }

            String syarat = relasi.getKodePrasyarat();
            if (visited.contains(syarat)) {
                continue;
            }
            visited.add(syarat);

            if (!mahasiswa.isLulus(syarat)) {
                telusuri(syarat, daftarPrasyarat, mahasiswa, belumLulus, visited);
                if (!belumLulus.contains(syarat)) {
                    belumLulus.add(syarat);
                }
            }
        }
    }
}

