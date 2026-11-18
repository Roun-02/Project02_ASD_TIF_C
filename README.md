# Sistem Rekomendasi Pengambilan Mata Kuliah

## Nama Anggota Kelompok : 

- **Roganda Tua Tampubolon - 255150201111017**
- **I Putu Nara Surya Wibawa - 255150200111027**
- **Jogi Christian Siburian - 255150200111003**


## Deskripsi Proyek

Program ini adalah sistem rekomendasi pengambilan mata kuliah untuk semester berikutnya (Ganjil/Genap) berdasarkan riwayat kelulusan mahasiswa dan aturan prasyarat kurikulum FILKOM UB.

Program menerima tiga berkas masukan (`matakuliah.csv`, `prasyarat.csv`, dan `mhs_xx.txt`) lalu menghasilkan:
1. **Daftar mata kuliah yang bisa diambil** pada semester berikutnya (ditawarkan pada semester target, belum pernah lulus, dan seluruh prasyarat terpenuhi).
2. **Daftar mata kuliah yang belum bisa diambil** beserta rincian mata kuliah prasyarat yang belum lulus.
3. **Persyaratan khusus Skripsi (`SKR`)**: hanya dapat diambil apabila seluruh mata kuliah wajib lainnya telah lulus.

---

## Struktur Folder dan File

```text
Project02_ASD_TIF_C/
├── assets/
│   ├── img/
│   │   ├── Mahasiswa_01.png
│   │   ├── Mahasiswa_02.png
│   │   └── Mahasiswa_03.png
│   ├── matakuliah.csv
│   ├── prasyarat.csv
│   ├── mhs_01.txt
│   ├── mhs_02.txt
│   └── mhs_03.txt
├── src/
│   ├── datastructure/
│   │   ├── HasilEvaluasiList.java
│   │   ├── HasilEvaluasiNode.java
│   │   ├── MataKuliahList.java
│   │   ├── MataKuliahNode.java
│   │   ├── PrasyaratList.java
│   │   ├── PrasyaratNode.java
│   │   ├── StringList.java
│   │   └── StringNode.java
│   ├── io/
│   │   ├── MahasiswaReader.java
│   │   ├── MatakuliahReader.java
│   │   ├── OutputFormatter.java
│   │   └── PrasyaratReader.java
│   ├── model/
│   │   ├── HasilEvaluasiMK.java
│   │   ├── Mahasiswa.java
│   │   ├── MataKuliah.java
│   │   └── Prasyarat.java
│   ├── service/
│   │   ├── PrasyaratChecker.java
│   │   └── RekomendasiService.java
│   └── Main.java
├── .gitignore
├── Instruksi.pdf
└── README.md
```

---

## Struktur Data yang Digunakan & Alasannya

Proyek ini menggunakan **Singly Linked List** (hanya 1 arah pointer `next`):

* **Alasan Penggunaan**:
  1. **Mudah diimplementasikan dan lebih simpel**: Struktur tiap simpul hanya menyimpan data dan satu referensi `next`, sehingga alur penyimpanan dan penelusuran data mudah dipahami, serta ditulis.
  2. **Ukuran dinamis**: Kapasitas penyimpanan untuk daftar mata kuliah, prasyarat, riwayat kelulusan, dan hasil evaluasi dapat bertambah secara fleksibel sesuai isi berkas masukan tanpa harus menentukan batas ukuran tetap di awal seperti array statis.
  3. **Hemat memori per simpul**: Karena hanya menyimpan satu pointer searah (`next`), penggunaan memori lebih ringan dibanding struktur berantai dua arah (*doubly linked list*).
  4. **Cukup efisien untuk skala data kurikulum**: Dengan 37 mata kuliah wajib dan 19 relasi prasyarat, proses pembacaan, pencarian, dan penelusuran prasyarat berjalan cepat tanpa *overhead* struktur data yang lebih berat.

---

## Alur Kerja Algoritma

1. **Pembacaan Data**: Membaca `matakuliah.csv`, `prasyarat.csv`, dan `mhs_xx.txt` lalu menyimpannya ke dalam Singly Linked List.
2. **Filter Semester & Kelulusan**: Menyeleksi mata kuliah yang ditawarkan pada semester target (`Ganjil`, `Genap`, atau `Keduanya`) serta melewati mata kuliah yang sudah lulus.
3. **Pengecekan Prasyarat**:
   - **Mata Kuliah Reguler**: Menelusuri rantai prasyarat secara rekursif pada `PrasyaratList` (dilengkapi `visited` list untuk mencegah duplikasi maupun *infinite loop*) guna menemukan semua prasyarat yang belum lulus.
   - **Skripsi (`SKR`)**: Memeriksa seluruh mata kuliah wajib pada `MataKuliahList` untuk memastikan semuanya sudah lulus.
4. **Klasifikasi & Cetak Output**: Memisahkan mata kuliah ke daftar *bisa diambil* (prasyarat belum lulus kosong) dan *belum bisa diambil* (beserta alasan), lalu menampilkannya ke konsol.

---

## Format Berkas Masukan

* **`matakuliah.csv`** (`;`):
  ```csv
  Kode;Nama;sks;semester;ganjil/genap
  RPL;Rekayasa Perangkat Lunak;4;1;Ganjil
  ```
* **`prasyarat.csv`** (`;`):
  ```csv
  prasyarat;matakuliah
  PDAS;PLAN
  ```
* **`mhs_xx.txt`**:
  ```text
  semester_berikutnya=genap
  lulus=RPL,PDAS,PKK,AOK,KAL,STP,AGM
  ```

---

## Hasil Pengujian (Output Program)

### 1. Mahasiswa 01 (`assets/mhs_01.txt`)
* **Input**:
  - `semester_berikutnya=genap`
  - `lulus=RPL,PDAS,PKK,AOK,KAL,STP,AGM` (7 MK : lulus seluruh MK wajib Semester 1).
* **Output & Analisis**:
  - **Bisa diambil (11 MK)**: Seluruh MK Semester 2 (`BD`, `PLAN`, `SO`, `MD`, `AL`, `EP`, `BING`) sudah memenuhi prasyarat Semester 1 (`PDAS`, `AOK`, `KAL`), ditambah MK Genap tanpa prasyarat di semester atas (`PANC`, `KWU`, `KWN`, `CAP`).
  - **Belum bisa diambil (5 MK)**:
    - `PAW` terhalang rantai prasyarat `SO, IMK`.
    - `DAA` terhalang rantai prasyarat `PLAN, ASD`.
    - `KI` terhalang rantai prasyarat `SO, JK`.
    - `KALJ` terhalang rantai prasyarat `AL, KA`.
    - `SKR` belum bisa diambil karena masih ada 29 MK wajib yang belum lulus.

**Hasil Screenshoot :** 

![Hasil Output Mahasiswa 01](assets/img/Mahasiswa_01.png)

---

### 2. Mahasiswa 02 (`assets/mhs_02.txt`)
* **Input**:
  - `semester_berikutnya=ganjil`
  - `lulus=RPL,PDAS,PKK,AOK,KAL,STP,AGM,BD,PLAN,MD,AL,EP,BING,APS,ASD,KA,MN,PANC,KWU,KWN` (20 MK : sudah lulus Semester 1, hampir semua Semester 2 **kecuali `SISTEM OPERAASI (SO)`**, sebagian Semester 3 **kecuali `JARINGAN KOMPUTER (JK)` & `INTERAKSI MANUSIA & KOMPUTER (IMK)`**, serta 3 MK umum Semester 4).
* **Output & Analisis**:
  - **Bisa diambil (4 MK)**: `PAPB` (prasyarat `APS` sudah lulus), serta `MPPI`, `BIND`, dan `PKL` (tidak memiliki prasyarat).
  - **Belum bisa diambil (7 MK)**:
    - `JK` dan `IMK` terhalang karena belum lulus `SO`.
    - `JN` terhalang rantai `SO, JK` dan `KG` terhalang rantai `SO, IMK` (efek berantai dari belum lulus `SO`).
    - `JST` dan `SI` terhalang karena belum lulus `KALJ` (meskipun `KA` sudah lulus).
    - `SKR` belum bisa diambil karena masih ada 16 MK wajib yang belum lulus.

**Hasil Screenshoot :** 
![Hasil Output Mahasiswa 02](assets/img/Mahasiswa_02.png)

---

### 3. Mahasiswa 03 (`assets/mhs_03.txt`)
* **Input**:
  - `semester_berikutnya=ganjil`
  - `lulus=RPL,PDAS,PKK,AOK,KAL,STP,AGM,BD,PLAN,SO,MD,AL,EP,BING,APS,ASD,JK,KA,MN,IMK,PAW,DAA,KI,KALJ,PANC,KWU,KWN,CAP` (28 MK : sudah lulus seluruh MK wajib Semester 1–4 ditambah `CAP` Semester 6).
* **Output & Analisis**:
  - **Bisa diambil (8 MK)**: Seluruh MK wajib Semester 5 (`PAPB`, `JN`, `KG`, `JST`, `SI`, `MPPI`, `BIND`) sudah memenuhi semua prasyarat Semester 1–4, ditambah `PKL` (Semester 7).
  - **Belum bisa diambil (1 MK)**:
    - Hanya `SKR` (Skripsi) yang belum bisa diambil karena masih menyisakan 8 MK wajib (`PAPB, JN, KG, JST, SI, MPPI, BIND, PKL`).

**Hasil Screenshoot :** 
![Hasil Output Mahasiswa 03](assets/img/Mahasiswa_03.png)

---

## Cara Menjalankan Program

### Kompilasi
```bash
javac -d bin src/datastructure/*.java src/model/*.java src/io/*.java src/service/*.java src/Main.java
```

### Eksekusi
Menjalankan dengan berkas default (`assets/mhs_01.txt`):
```bash
java -cp bin Main
```

Menjalankan dengan berkas mahasiswa tertentu:
```bash
java -cp bin Main assets/mhs_02.txt
```

