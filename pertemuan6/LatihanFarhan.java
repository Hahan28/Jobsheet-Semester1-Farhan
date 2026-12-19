import java.util.Scanner;

public class LatihanFarhan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Nama: ");
        String nama = input.nextLine();

        System.out.print("Berat badan (kg): ");
        double berat = input.nextDouble();

        System.out.print("Durasi olahraga (menit): ");
        int durasi = input.nextInt();

        System.out.print("Nilai MET: ");
        double met = input.nextDouble();

        double kalori = met * berat * (durasi / 60.0);

        System.out.println("Halo, " + nama);
        System.out.printf("Kalori terbakar: %.2f kkal%n", kalori);

        int kaloriBulat = (int) kalori;
        System.out.println("Dibulatkan (casting): " + kaloriBulat + " kkal");
    }
}
