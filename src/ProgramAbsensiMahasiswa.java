import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

// Kelas untuk merepresentasikan Mahasiswa
record Mahasiswa(String nim, String nama) {

    @Override
    public String toString() {
        return "NIM: " + nim + ", Nama: " + nama;
    }
}

// Kelas utama untuk mengelola Absensi
public class ProgramAbsensiMahasiswa {

    // Daftar semua mahasiswa
    private final List<Mahasiswa> daftarMahasiswa;
    // Peta (Map) untuk menyimpan data absensi: NIM -> Jumlah Kehadiran
    private final Map<String, Integer> dataAbsensi;
    // Scanner untuk input pengguna
    private final Scanner scanner;

    public ProgramAbsensiMahasiswa() {
        daftarMahasiswa = new ArrayList<>();
        dataAbsensi = new HashMap<>();
        scanner = new Scanner(System.in);
        // Data awal (opsional)
        tambahMahasiswa("12345678", "Budi Santoso");
        tambahMahasiswa("87654321", "Siti Aisyah");
    }

    // Metode untuk menambahkan mahasiswa baru
    public void tambahMahasiswa(String nim, String nama) {
        Mahasiswa mhs = new Mahasiswa(nim, nama);
        daftarMahasiswa.add(mhs);
        dataAbsensi.putIfAbsent(nim, 0); // Inisialisasi kehadiran = 0
        System.out.println("Mahasiswa " + nama + " dengan NIM " + nim + " berhasil ditambahkan.");
    }

    // Metode untuk mencatat absensi
    public void catatAbsensi() {
        System.out.println("\n--- Catat Absensi ---");
        System.out.print("Masukkan NIM Mahasiswa yang Hadir: ");
        String nim = scanner.nextLine(); // Variabel nim dideklarasikan di sini

        if (dataAbsensi.containsKey(nim)) {
            ProgramAbsensi(nim);
        } else {
            System.out.println(" Error: Mahasiswa dengan NIM " + nim + " tidak ditemukan.");
        }
    }

    private void ProgramAbsensi(String nim) {
        int kehadiranSebelumnya = dataAbsensi.get(nim);
        dataAbsensi.put(nim, kehadiranSebelumnya + 1);

        String namaMahasiswa = cariNamaMahasiswa(nim);

        System.out.println("Absensi untuk " + namaMahasiswa + " (" + nim + ") berhasil dicatat.");
        System.out.println("Total kehadiran sekarang: " + dataAbsensi.get(nim) + " kali.");
        // AKHIR BLOK KODE
    }

    // Metode bantuan untuk mencari nama mahasiswa berdasarkan NIM
    private String cariNamaMahasiswa(String nim) {
        for (Mahasiswa mhs : daftarMahasiswa) {
            if (mhs.nim().equals(nim)) {
                return mhs.nama();
            }
        }
        return "[Nama Tidak Dikenal]";
    }

    // Metode untuk menampilkan laporan absensi
    public void tampilkanLaporanAbsensi() {
        System.out.println("\n--- Laporan Absensi Mahasiswa ---");
        if (daftarMahasiswa.isEmpty()) {
            System.out.println("Belum ada data mahasiswa.");
            return;
        }

        System.out.printf("%-10s | %-20s | %s\n", "NIM", "Nama", "Total Kehadiran");
        System.out.println("------------------------------------------");

        for (Mahasiswa mhs : daftarMahasiswa) {
            String nim = mhs.nim();
            String nama = mhs.nama();
            // Ambil jumlah kehadiran, default 0 jika belum pernah diabsen (seharusnya sudah ada di Map)
            int kehadiran = dataAbsensi.getOrDefault(nim, 0);

            System.out.printf("%-10s | %-20s | %d\n", nim, nama, kehadiran);
        }
        System.out.println("------------------------------------------");
    }

    // Metode utama untuk menjalankan menu program
    public void jalankanMenu() {
        int pilihan;
        do {
            System.out.println("\n========== Program Absensi Sederhana ==========");
            System.out.println("1. Tambah Mahasiswa Baru");
            System.out.println("2. Catat Absensi (Mahasiswa Hadir)");
            System.out.println("3. Tampilkan Laporan Absensi");
            System.out.println("4. Keluar");
            System.out.print("Masukkan pilihan Anda (1-4): ");

            // Penanganan input yang tidak valid (bukan angka)
            if (scanner.hasNextInt()) {
                pilihan = scanner.nextInt();
                scanner.nextLine(); // Membersihkan newline character setelah nextInt()
            } else {
                System.out.println(" Input tidak valid. Silakan masukkan angka.");
                scanner.nextLine(); // Membersihkan input yang salah
                pilihan = 0; // Set pilihan menjadi 0 agar loop berlanjut
                continue;
            }

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan NIM Mahasiswa: ");
                    String nimBaru = scanner.nextLine();
                    System.out.print("Masukkan Nama Mahasiswa: ");
                    String namaBaru = scanner.nextLine();
                    tambahMahasiswa(nimBaru, namaBaru);
                    break;
                case 2:
                    catatAbsensi();
                    break;
                case 3:
                    tampilkanLaporanAbsensi();
                    break;
                case 4:
                    System.out.println(" Program Selesai. Sampai jumpa!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
        } while (pilihan != 4);

        scanner.close();
    }

    // Metode main untuk menjalankan aplikasi
    public static void main(String[] args) {
        ProgramAbsensiMahasiswa app = new ProgramAbsensiMahasiswa();
        app.jalankanMenu();
    }
}