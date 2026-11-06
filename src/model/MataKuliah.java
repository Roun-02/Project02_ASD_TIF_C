package model;

/**
 * Responsibility: Menyimpan representasi data murni (POJO) dari satu mata kuliah.
 * Kelas ini TIDAK BOLEH mengandung logika bisnis atau manipulasi graf.
 */
public class MataKuliah {
    // TODO: Definisikan atribut mata kuliah sesuai spesifikasi berkas matakuliah.csv:
    // - kode : String (contoh: "SO", "AL", "PLAN")
    // - nama : String (contoh: "Sistem Operasi", "Aljabar Linear")
    // - sks : int (contoh: 2, 3, 5)
    // - semester : int (contoh: 1, 2, 3, 4, ...)
    // - term : String ("Ganjil", "Genap", atau "Keduanya")
    private String kode;
    private String nama;
    private int sks;
    private int semester;
    private String term;

    /**
     * TODO: Konstruktor untuk menginisialisasi semua field mata kuliah.
     */
    public MataKuliah(String kode, String nama, int sks, int semester, String term) {
        // TODO: Isi inisialisasi atribut dengan parameter
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
        this.semester = semester;
        this.term = term;
    }

    // TODO: Buat Getter untuk masing-masing atribut (getKode, getNama, getSks, getSemester, getTerm)
    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public int getSks() {
        return sks;
    }

    public int getSemester() {
        return semester;
    }

    public String getTerm() {
        return term;
    }

    /**
     * TODO: Override method toString() untuk memudahkan debugging atau print sederhana.
     * Contoh format: "SO - Sistem Operasi (5 SKS)"
     */
    @Override
    public String toString() {
        // TODO: Kembalikan representasi string yang informatif
        return kode + " " + nama + " " + sks + " SKS";
    }
}

