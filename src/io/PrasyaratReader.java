package io;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.UncheckedIOException;
import datastructure.PrerequisiteDAG;

public class PrasyaratReader {

    public void bacaDanBangunRelasi(String filePath, PrerequisiteDAG graph) {
        if (filePath == null || filePath.trim().isEmpty()) {
            throw new IllegalArgumentException("Path berkas prasyarat tidak boleh kosong");
        }
        if (graph == null) {
            throw new IllegalArgumentException("Graph tidak boleh null");
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            reader.readLine();

            String line;
            int lineNumber = 1;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split(";", -1);
                if (parts.length < 2 || parts[0].trim().isEmpty() || parts[1].trim().isEmpty()) {
                    throw new IllegalArgumentException(
                            "Format prasyarat tidak valid pada baris " + lineNumber + ": " + line);
                }

                String prasyarat = parts[0].trim();
                String matakuliah = parts[1].trim();
                graph.addPrerequisiteEdge(prasyarat, matakuliah);
            }
        } catch (IOException e) {
            throw new UncheckedIOException("Gagal membaca berkas prasyarat: " + filePath, e);
        }
    }
}
