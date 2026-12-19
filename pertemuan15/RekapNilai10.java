import java.util.Scanner;

public class RekapNilai10 { 
    static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return 0.35 * kuis + 0.15 * uts + 0.30 * uas + 0.20 * rataTugas;
    }

    static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int jumlah = 0, lulus = 0, tidakLulus = 0;
        char jawab;

        do {
            System.out.print("Nama: ");
            String nama = sc.nextLine();

            double kuis, uts, uas, tugas, totalTugas = 0;

            do {
                System.out.print("Nilai Kuis (0-100): ");
                kuis = Double.parseDouble(sc.nextLine());
                if (kuis < 0 || kuis > 100) System.out.println("Nilai harus 0-100");
            } while (kuis < 0 || kuis > 100);

            do {
                System.out.print("Nilai UTS (0-100): ");
                uts = Double.parseDouble(sc.nextLine());
                if (uts < 0 || uts > 100) System.out.println("Nilai harus 0-100");
            } while (uts < 0 || uts > 100);

            do {
                System.out.print("Nilai UAS (0-100): ");
                uas = Double.parseDouble(sc.nextLine());
                if (uas < 0 || uas > 100) System.out.println("Nilai harus 0-100");
            } while (uas < 0 || uas > 100);

            for (int t = 1; t <= 5; t++) {
                do {
                    System.out.print("Nilai Tugas " + t + " (0-100): ");
                    tugas = Double.parseDouble(sc.nextLine());
                    if (tugas < 0 || tugas > 100) System.out.println("Nilai harus 0-100");
                } while (tugas < 0 || tugas > 100);
                totalTugas += tugas;
            }
            double rataTugas = totalTugas / 5;

            double na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(na);
            System.out.println(nama + " | NA: " + na + " | " + status);

            jumlah++;
            if (status.equals("LULUS")) {
                lulus++;
            } else {
                tidakLulus++;
            }

            System.out.print("Tambah mahasiswa? (y/t): ");
            jawab = sc.nextLine().charAt(0);
        } while (jawab == 'y' || jawab == 'Y');

        System.out.println("Jumlah mahasiswa : " + jumlah);
        System.out.println("Jumlah lulus     : " + lulus);
        System.out.println("Jumlah tidak lulus: " + tidakLulus);
    }
}