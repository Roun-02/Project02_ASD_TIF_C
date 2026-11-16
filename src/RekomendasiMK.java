import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class RekomendasiMK {

    // ===== Struktur data buatan sendiri: singly linked list =====
    static class Node<T> {
        T data;
        Node<T> next;
        Node(T data) { this.data = data; }
    }

    static class DaftarTaut<T> {
        Node<T> head, tail;
        int size;

        void tambah(T data) {
            Node<T> n = new Node<>(data);
            if (head == null) { head = tail = n; }
            else { tail.next = n; tail = n; }
            size++;
        }
    }

    // ===== Satu MK = satu simpul graf =====
    static class MataKuliah {
        String kode, nama, tipe; // tipe: "ganjil" atau "genap"
        int sks;
        boolean lulus = false;
        DaftarTaut<MataKuliah> prasyarat = new DaftarTaut<>(); // adjacency list (sisi masuk)

        MataKuliah(String kode, String nama, int sks, String tipe) {
            this.kode = kode; this.nama = nama; this.sks = sks; this.tipe = tipe;
        }
    }

    static DaftarTaut<MataKuliah> semuaMK = new DaftarTaut<>();

    // Cari MK berdasarkan kode: telusuri linked list, O(V)
    static MataKuliah cari(String kode) {
        for (Node<MataKuliah> p = semuaMK.head; p != null; p = p.next) {
            if (p.data.kode.equalsIgnoreCase(kode)) return p.data;
        }
        return null;
    }

    static boolean adalahSkripsi(MataKuliah m) {
        return m.nama.toLowerCase().contains("skripsi");
    }

    // Format matakuliah.csv (pemisah ;): Kode;Nama;sks;semester;ganjil/genap
    // Kolom terakhir bisa "Ganjil", "Genap", atau "Keduanya" (contoh: Skripsi)
    static void bacaMatakuliah(String file) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String baris;
            while ((baris = br.readLine()) != null) {
                String[] f = baris.split(";");
                if (f.length < 5) continue;
                try {
                    int sks = Integer.parseInt(f[2].trim());
                    semuaMK.tambah(new MataKuliah(f[0].trim(), f[1].trim(), sks,
                            f[4].trim().toLowerCase()));
                } catch (NumberFormatException e) {
                    // baris header, lewati
                }
            }
        }
    }

    // Format prasyarat.csv (pemisah ;): prasyarat;matakuliah
    // Kolom 1 = MK prasyarat, kolom 2 = MK yang butuh prasyarat itu
    static void bacaPrasyarat(String file) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String baris;
            while ((baris = br.readLine()) != null) {
                String[] f = baris.split(";");
                if (f.length < 2) continue;
                MataKuliah pra = cari(f[0].trim());
                MataKuliah mk = cari(f[1].trim());
                if (mk != null && pra != null) mk.prasyarat.tambah(pra);
            }
        }
    }

    // Format mhs_xx.txt: satu kode MK lulus per baris + satu baris "Ganjil"/"Genap"
    static String bacaMahasiswa(String file) throws IOException {
        String semester = "";
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String baris;
            while ((baris = br.readLine()) != null) {
                baris = baris.trim();
                if (baris.isEmpty()) continue;
                if (baris.equalsIgnoreCase("ganjil") || baris.equalsIgnoreCase("genap")) {
                    semester = baris.toLowerCase();
                } else {
                    MataKuliah mk = cari(baris);
                    if (mk != null) mk.lulus = true;
                }
            }
        }
        return semester;
    }

    public static void main(String[] args) throws IOException {
        if (args.length < 3) {
            System.out.println("Pakai: java RekomendasiMK matakuliah.csv prasyarat.csv mhs_xx.txt");
            return;
        }
        bacaMatakuliah(args[0]);
        bacaPrasyarat(args[1]);
        String semester = bacaMahasiswa(args[2]);

        // Skripsi: semua MK wajib lain harus lulus dulu
        int sisaSelainSkripsi = 0;
        for (Node<MataKuliah> p = semuaMK.head; p != null; p = p.next) {
            if (!p.data.lulus && !adalahSkripsi(p.data)) sisaSelainSkripsi++;
        }

        DaftarTaut<MataKuliah> bisa = new DaftarTaut<>();
        DaftarTaut<String> tidakBisa = new DaftarTaut<>();

        for (Node<MataKuliah> p = semuaMK.head; p != null; p = p.next) {
            MataKuliah mk = p.data;
            if (mk.lulus) continue;

            StringBuilder alasan = new StringBuilder();

            if (!mk.tipe.equals("keduanya") && !mk.tipe.equals(semester)) {
                alasan.append("tidak ditawarkan semester ").append(semester);
            }

            if (adalahSkripsi(mk)) {
                if (sisaSelainSkripsi > 0) {
                    if (alasan.length() > 0) alasan.append("; ");
                    alasan.append("masih ").append(sisaSelainSkripsi).append(" MK wajib belum lulus");
                }
            } else {
                StringBuilder belum = new StringBuilder();
                for (Node<MataKuliah> q = mk.prasyarat.head; q != null; q = q.next) {
                    if (!q.data.lulus) {
                        if (belum.length() > 0) belum.append(", ");
                        belum.append(q.data.kode);
                    }
                }
                if (belum.length() > 0) {
                    if (alasan.length() > 0) alasan.append("; ");
                    alasan.append("belum lulus ").append(belum);
                }
            }

            if (alasan.length() == 0) bisa.tambah(mk);
            else tidakBisa.tambah(mk.kode + ": " + alasan);
        }

        System.out.println("Daftar MK yang bisa diambil:");
        int no = 1;
        for (Node<MataKuliah> p = bisa.head; p != null; p = p.next, no++) {
            System.out.println(no + ". " + p.data.kode + " " + p.data.nama + " " + p.data.sks + " SKS");
        }

        System.out.println("Daftar MK yang belum bisa diambil semester depan:");
        for (Node<String> p = tidakBisa.head; p != null; p = p.next) {
            System.out.println(p.data);
        }
    }
}