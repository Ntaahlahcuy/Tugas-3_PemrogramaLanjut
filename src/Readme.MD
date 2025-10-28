# 💻 Aplikasi Absensi Mahasiswa Sederhana (Console-Based)

Aplikasi berbasis konsol sederhana yang dikembangkan dengan Java untuk mengelola dan mencatat absensi mahasiswa. Proyek ini menggunakan struktur data dasar seperti `List` dan `Map` untuk penyimpanan data.

## Fitur Utama

* **Pendaftaran Mahasiswa:** Menambahkan data Mahasiswa (NIM dan Nama).
* **Pencatatan Absensi:** Mencatat kehadiran mahasiswa berdasarkan NIM.
* **Laporan Absensi:** Menampilkan total rekapitulasi kehadiran setiap mahasiswa dalam bentuk tabel.

## 🛠️ Persyaratan Sistem

* **Java Development Kit (JDK):** Versi 8 atau lebih tinggi.
* **Lingkungan Pengembangan (IDE):** Direkomendasikan IntelliJ IDEA atau Eclipse.

## 🚀 Cara Menjalankan

### Menggunakan Command Line (Terminal)

1.  **Kompilasi:** Buka terminal di folder proyek dan kompilasi file Java:
    ```bash
    javac AplikasiAbsensi.java Mahasiswa.java
    ```
2.  **Jalankan:** Eksekusi file kelas yang sudah terkompilasi:
    ```bash
    java AplikasiAbsensi
    ```

### Menggunakan IDE

1.  Buka proyek di IntelliJ IDEA atau Eclipse.
2.  Jalankan *class* `AplikasiAbsensi` (klik kanan pada file dan pilih Run).

## 📄 Struktur Kode

| File/Class | Deskripsi |
| :--- | :--- |
| **`AplikasiAbsensi.java`** | Kelas utama yang berisi logika aplikasi, menu interaktif, dan manajemen data absensi. |
| **`Mahasiswa.java`** | Kelas model (POJO) untuk merepresentasikan entitas mahasiswa (`nim`, `nama`). |

## ⚙️ Detail Metode (JavaDoc)

Dokumentasi rinci untuk setiap kelas dan metode telah tersedia dalam format **JavaDoc** di dalam *source code*. Untuk menghasilkan dokumentasi HTML:

1.  **Di IntelliJ IDEA:** Pilih **Tools** $\rightarrow$ **Generate Javadoc...**
2.  Pilih scope proyek dan tentukan folder output (misalnya, folder `docs`).

### Contoh Metode Kunci:

| Method | Fungsi | Parameter |
| :--- | :--- | :--- |
| `tambahMahasiswa` | Mendaftarkan mahasiswa baru ke sistem. | `(String nim, String nama)` |
| `catatAbsensi` | Meminta input NIM dan memvalidasi/memproses absensi. | *Tidak ada* |
| `prosesPencatatanAbsensi` | Logika inti *increment* kehadiran. (Private) | `(String nim)` |
| `tampilkanLaporanAbsensi` | Mencetak semua data kehadiran ke konsol. | *Tidak ada* |

---

*Dikembangkan sebagai latihan sederhana dalam OOP dan penggunaan struktur data.*