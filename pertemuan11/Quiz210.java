// Name : Farhan Rizqi Ainul Yakin
// NIM  : 264107020116
// Class: TI-1I 
 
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

        int rakTerpanas = 0, kritis = 0;
        double tertinggi = 0;

        // Badan inner loop dijalankan sebanyak 7 kali pada rak 1 (3 kali) dan rak 2 (4 kali), termasuk input -1 untuk mengakhiri pembacaan suhu 
        int rak = 1;
        while (rak <= jumlahRak) {
            System.out.println("Rak " + rak + " (ketik -1 untuk selesai)");
            double total = 0;
            int jumlah = 0;

            while (true) {
                System.out.print("  Suhu: ");
                double suhu = sc.nextDouble();
                if (suhu == -1) break;
                total += suhu;
                jumlah++;
            }

            double rata = 0;
            String status = "Tidak Ada Data";
            if (jumlah > 0) {
                rata = total / jumlah;
                if (rata >= 30 + k) {
                    status = "Kritis";
                    kritis++;
                } else {
                    status = "Normal";
                }
                if (rakTerpanas == 0 || rata > tertinggi) {
                    rakTerpanas = rak;
                    tertinggi = rata;
                }
            }

            System.out.printf("  Pembacaan: %d | Rata: %.2f | %s%n", jumlah, rata, status);
            rak++;
        }

        System.out.println("==============================");
        System.out.println("Rak terpanas        : " + rakTerpanas);
        System.out.printf("Rata-rata tertinggi : %.2f%n", tertinggi);
        System.out.println("Jumlah rak Kritis   : " + kritis); 

        sc.close();
    }
}