import java.util.Scanner;

public class EvaluasiInternet10 {

    static double hitungRataRata(double[] hasil, int gagal) {
        if (gagal == 5) {
            return 0;
        }
        double total = 0;
        for (int i = 0; i < 5; i++) {
            total += hasil[i];
        }
        double rata = total / (5 - gagal);
        return rata;
    }

    static String tentukanStatus(double rata) {
        if (rata >= 20) {
            return "LAYAK";
        } else {
            return "TIDAK LAYAK";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] hasil = new double[5];
        int gagal = 0;

        for (int i = 0; i < 5; i++) {
            System.out.print("Masukkan hasil uji ke-" + (i + 1) + " (Mbps): ");
            hasil[i] = sc.nextDouble();
        }

        for (int i = 0; i < 5; i++) {
            if (hasil[i] == 0) {
                gagal++;
            }
        }

        double rata = hitungRataRata(hasil, gagal);
        String status = tentukanStatus(rata);

        System.out.println("Jumlah uji gagal : " + gagal);
        System.out.println("Rata-rata uji berhasil : " + rata + " Mbps");
        System.out.println("Status : " + status);
    }
}
