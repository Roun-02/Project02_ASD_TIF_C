package io;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import model.MataKuliah;
import datastructure.MyLinkedList;

public class MatakuliahReader {

    public MyLinkedList<MataKuliah> bacaFile(String filePath) {
        MyLinkedList<MataKuliah> daftarMataKuliah = new MyLinkedList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line = reader.readLine();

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

                    MataKuliah mataKuliah = new MataKuliah(kode, nama, sks, semester, term);
                    daftarMataKuliah.add(mataKuliah);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return daftarMataKuliah;
    }
}
