
import java.util.Scanner;

public class JadwalPiket {

    static Scanner input = new Scanner(System.in);

    static String[] nama;
    static int[] bebanTugas;
    static int[] jumlahPiket;
    static String[][] jadwal;

    static int jumlahMahasiswa = 0;
    static int jumlahHari = 0;

    // Input data mahasiswa
    static void inputData() {

        System.out.print("Masukkan jumlah mahasiswa: ");
        int n = input.nextInt();
        input.nextLine();

        if (n < 2 || n > 50) {
            System.out.println("Jumlah mahasiswa harus 2-50!");
            return;
        }

        jumlahMahasiswa = n;

        nama = new String[n];
        bebanTugas = new int[n];
        jumlahPiket = new int[n];

        for (int i = 0; i < n; i++) {

            System.out.println("\nMahasiswa ke-" + (i + 1));

            System.out.print("Nama: ");
            nama[i] = input.nextLine();

            System.out.print("Beban tugas (0-100): ");
            int beban = input.nextInt();
            input.nextLine();

            while (beban < 0 || beban > 100) {
                System.out.println("Beban tugas harus 0-100!");
                System.out.print("Masukkan kembali: ");
                beban = input.nextInt();
                input.nextLine();
            }

            bebanTugas[i] = beban;
            jumlahPiket[i] = 0;
        }

        System.out.println("\nData mahasiswa berhasil disimpan!");
    }

    // Membuat jadwal piket otomatis
    static void buatJadwal() {

        if (jumlahMahasiswa < 2) {
            System.out.println("Input data mahasiswa terlebih dahulu!");
            return;
        }

        System.out.print("Masukkan jumlah hari piket: ");
        int hari = input.nextInt();
        input.nextLine();

        if (hari < 1 || hari > 30) {
            System.out.println("Jumlah hari harus 1-30!");
            return;
        }

        jumlahHari = hari;
        jadwal = new String[hari][2];

        for (int h = 0; h < hari; h++) {

            int pertama = -1;
            int kedua = -1;

            // Mencari dua mahasiswa dengan prioritas terendah
            for (int i = 0; i < jumlahMahasiswa; i++) {

                int prioritas = bebanTugas[i]
                              + (jumlahPiket[i] * 10);

                if (pertama == -1 ||
                    prioritas < bebanTugas[pertama]
                    + (jumlahPiket[pertama] * 10)) {

                    kedua = pertama;
                    pertama = i;

                } else if (kedua == -1 ||
                    prioritas < bebanTugas[kedua]
                    + (jumlahPiket[kedua] * 10)) {

                    kedua = i;
                }
            }

            // Menyimpan jadwal piket
            jadwal[h][0] = nama[pertama];
            jadwal[h][1] = nama[kedua];

            jumlahPiket[pertama]++;
            jumlahPiket[kedua]++;
        }

        System.out.println("\nJadwal piket berhasil dibuat!");
    }

    // Menampilkan jadwal piket
    static void tampilJadwal() {

        if (jadwal == null) {
            System.out.println("Jadwal belum dibuat!");
            return;
        }

        System.out.println("\n===== JADWAL PIKET KELAS =====");

        for (int i = 0; i < jumlahHari; i++) {

            System.out.println(
                "Hari ke-" + (i + 1) + ": "
                + jadwal[i][0] + " dan "
                + jadwal[i][1]
            );
        }

        System.out.println("\n===== JUMLAH PIKET =====");

        for (int i = 0; i < jumlahMahasiswa; i++) {

            System.out.println(
                nama[i] + " : "
                + jumlahPiket[i] + " kali"
            );
        }
    }

    // Menu utama
    public static void main(String[] args) {

        int pilihan;

        do {

            System.out.println("\n==============================");
            System.out.println(" PROGRAM PENJADWALAN PIKET");
            System.out.println("==============================");
            System.out.println("1. Input Data Mahasiswa");
            System.out.println("2. Buat Jadwal Piket Otomatis");
            System.out.println("3. Tampilkan Jadwal Piket");
            System.out.println("4. Keluar");
            System.out.println("==============================");

            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {

                case 1:
                    inputData();
                    break;

                case 2:
                    buatJadwal();
                    break;

                case 3:
                    tampilJadwal();
                    break;

                case 4:
                    System.out.println(
                        "Program penjadwalan piket selesai."
                    );
                    break;

                default:
                    System.out.println(
                        "Pilihan tidak valid! Silakan coba lagi."
                    );
            }

        } while (pilihan != 4);

        input.close();
    }
}
