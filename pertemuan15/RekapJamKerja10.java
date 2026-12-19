import java.util.Scanner;

public class RekapJamKerja10 {

    static int cariJamTerbanyak(int[] jam) {
        int maks = jam[0];
        for (int i = 1; i < jam.length; i++) {
            if (jam[i] > maks) {
                maks = jam[i];
            }
        }
        return maks;
    }

    static String tentukanStatusLembur(int total) {
        if (total > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine();

        String[] nama = new String[jumlahPegawai];
        int[][] jam = new int[jumlahPegawai][5];
        int[] totalHari = new int[5];

        for (int p = 0; p < jumlahPegawai; p++) {
            System.out.print("Nama pegawai ke-" + (p + 1) + ": ");
            nama[p] = sc.nextLine();
            for (int h = 0; h < 5; h++) {
                int x;
                do {
                    System.out.print("Jam kerja hari " + (h + 1) + ": ");
                    x = sc.nextInt();
                    if (x < 0 || x > 12) {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                } while (x < 0 || x > 12);
                jam[p][h] = x;
            }
            sc.nextLine();
        }

        for (int p = 0; p < jumlahPegawai; p++) {
            int total = 0;
            for (int h = 0; h < 5; h++) {
                total += jam[p][h];
                totalHari[h] += jam[p][h];
            }
            int terbanyak = cariJamTerbanyak(jam[p]);
            String status = tentukanStatusLembur(total);
            System.out.println(nama[p] + " | total: " + total
                    + " | terbanyak: " + terbanyak + " | " + status);
        }

        int hariMax = 0;
        for (int h = 0; h < 5; h++) {
            System.out.println("Total hari " + (h + 1) + ": " + totalHari[h]);
            if (totalHari[h] > totalHari[hariMax]) {
                hariMax = h;
            }
        }
        System.out.println("Hari tertinggi: hari ke-" + (hariMax + 1));
    }
}
