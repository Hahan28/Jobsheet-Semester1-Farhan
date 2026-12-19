import java.util.Scanner;

public class Quiz210 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String nama = "Farhan Rizqi Ainul Yakin";
        int noAbsen = 10;
        int k = noAbsen % 5;
        System.out.println("Nama : " + nama);
        System.out.println("Kode personal K = " + k);
        System.out.print("Jumlah rak : ");
        int jumlahRak = sc.nextInt();

        int rakTerpanas = 0;
        double rataTertinggi = 0;
        boolean adaData = false;
        int jumlahKritis = 0;

        // Pada contoh ilustrasi, badan inner loop dijalankan 7 kali (3 di Rak 1 + 4 di Rak 2, termasuk input -1)
        int rak = 1;
        while (rak <= jumlahRak) {
            System.out.println("Rak " + rak + " (ketik -1 untuk selesai)");
            double total = 0;
            int jumlah = 0;

            while (true) {
                System.out.print("  Suhu: ");
                double suhu = sc.nextDouble();
                if (suhu == -1) {
                    break;
                }
                total += suhu;
                jumlah++;
            }

            double rata = 0;
            if (jumlah > 0) {
                rata = total / jumlah;
            }

            String status;
            if (jumlah == 0) {
                status = "Tidak Ada Data";
            } else if (rata >= 30 + k) {
                status = "Kritis";
                jumlahKritis++;
            } else {
                status = "Normal";
            }

            System.out.printf("  Pembacaan: %d | Rata: %.2f | %s%n", jumlah, rata, status);

            if (jumlah > 0) {
                if (!adaData || rata > rataTertinggi) {
                    rataTertinggi = rata;
                    rakTerpanas = rak;
                    adaData = true;
                }
            }
            rak++;
        }

        System.out.println("==============================");
        System.out.println("Rak terpanas        : " + rakTerpanas);
        System.out.printf("Rata-rata tertinggi : %.2f%n", rataTertinggi);
        System.out.println("Jumlah rak Kritis   : " + jumlahKritis);

        sc.close();
    }
}