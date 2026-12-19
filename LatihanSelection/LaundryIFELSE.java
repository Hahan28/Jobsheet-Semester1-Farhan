import java.util.Scanner;
public class LaundryIFELSE {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah cucian (kg): ");
        double jumlahCucian = sc.nextInt();

        double hargaSatuan;
        if (jumlahCucian < 3) {
            hargaSatuan = 7000;
        } else if (jumlahCucian >= 3 && jumlahCucian <= 6) {
            hargaSatuan = 6000;
        } else {
            hargaSatuan = 5000;
        }

        double totalHarga = jumlahCucian * hargaSatuan;
        System.out.println("Total harga laundry: " + totalHarga);
    
    }
    
}
