package io;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.UncheckedIOException;
import datastructure.MyLinkedList;
import model.Mahasiswa;

public class MahasiswaReader {

    public Mahasiswa bacaFile(String filePath) {
        if (filePath == null || filePath.trim().isEmpty()) {
            throw new IllegalArgumentException("Path berkas mahasiswa tidak boleh kosong");
        }

        String semesterTarget = "";
        MyLinkedList<String> daftarMKLulus = new MyLinkedList<String>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }

                if (line.startsWith("semester_berikutnya=")) {
                    semesterTarget = line.substring("semester_berikutnya=".length()).trim().toLowerCase();
                } else if (line.startsWith("lulus=")) {
                    String lulusData = line.substring("lulus=".length()).trim();
                    if (!lulusData.isEmpty()) {
                        String[] codes = lulusData.split(",");
                        for (int i = 0; i < codes.length; i++) {
                            String kode = codes[i].trim();
                            if (!kode.isEmpty() && !daftarMKLulus.contains(kode)) {
                                daftarMKLulus.add(kode);
                            }
                        }
                    }
                }
            }
        } catch (IOException e) {
            throw new UncheckedIOException("Gagal membaca berkas mahasiswa: " + filePath, e);
        }

        return new Mahasiswa(semesterTarget, daftarMKLulus);
    }
}
