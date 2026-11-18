package io;

import datastructure.HasilEvaluasiList;
import datastructure.StringList;
import model.HasilEvaluasiMK;
import model.MataKuliah;

public class OutputFormatter {

    public void cetakHasil(HasilEvaluasiList hasilEvaluasi) {
        System.out.println("Daftar MK yang bisa diambil:");
        int nomor = 1;

        for (int i = 0; i < hasilEvaluasi.size(); i++) {
            HasilEvaluasiMK hasil = hasilEvaluasi.get(i);
            if (hasil != null && hasil.isBisaDiambil()) {
                MataKuliah mk = hasil.getMataKuliah();
                System.out.printf("%d. %-6s %-28s %d SKS%n", nomor, mk.getKode(), mk.getNama(), mk.getSks());
                nomor++;
            }
        }

        System.out.println();
        System.out.println("Daftar MK yang belum bisa diambil semester depan:");

        for (int i = 0; i < hasilEvaluasi.size(); i++) {
            HasilEvaluasiMK hasil = hasilEvaluasi.get(i);
            if (hasil != null && !hasil.isBisaDiambil()) {
                MataKuliah mk = hasil.getMataKuliah();
                StringList prasyarat = hasil.getPrasyaratBelumLulus();
                StringBuilder builder = new StringBuilder();

                if (prasyarat != null) {
                    for (int j = 0; j < prasyarat.size(); j++) {
                        if (j > 0) {
                            builder.append(", ");
                        }
                        builder.append(prasyarat.get(j));
                    }
                }

                System.out.println(mk.getKode() + ": belum lulus " + builder.toString());
            }
        }
    }
}

