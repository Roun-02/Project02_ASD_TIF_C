package io;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.UncheckedIOException;
import datastructure.MataKuliahList;
import model.MataKuliah;

public class MatakuliahReader {

    public MataKuliahList bacaFile(String filePath) {
        if (filePath == null || filePath.trim().isEmpty()) {
            throw new IllegalArgumentException("Path berkas matakuliah tidak boleh kosong");
        }

        MataKuliahList daftarMK = new MataKuliahList();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            reader.readLine();

            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }

                String[] parts = line.split(";");
                if (parts.length >= 5) {
                    String kode = parts[0].trim();
                    String nama = parts[1].trim();
                    int sks = Integer.parseInt(parts[2].trim());
                    int semester = Integer.parseInt(parts[3].trim());
                    String term = parts[4].trim();

                    daftarMK.add(new MataKuliah(kode, nama, sks, semester, term));
                }
            }
        } catch (IOException e) {
            throw new UncheckedIOException("Gagal membaca berkas matakuliah: " + filePath, e);
        }

        return daftarMK;
    }
}

