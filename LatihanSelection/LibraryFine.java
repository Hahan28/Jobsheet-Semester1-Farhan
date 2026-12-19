import java.util.Scanner;

public class LibraryFine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int grandTotal = 0;
        char lanjut;

        do {
            System.out.print("Jumlah buku dipinjam: ");
            int jumlahBuku = sc.nextInt();
            int totalAnggota = 0;

            for (int i = 1; i <= jumlahBuku; i++) {
                System.out.print("Buku " + i + " terlambat (hari): ");
                int hari = sc.nextInt();

                if (hari == 0) {
                    System.out.println("Tidak ada denda");
                } else if (hari <= 7) {
                    totalAnggota += hari * 1000;
                } else {
                    totalAnggota += hari * 2000;
                }
            }

            System.out.println("Denda anggota: Rp" + totalAnggota);
            grandTotal += totalAnggota;

            System.out.print("Anggota lain? (y/n): ");
            lanjut = sc.next().charAt(0);
        } while (lanjut == 'y');

        System.out.println("Total seluruh denda: Rp" + grandTotal);
        sc.close();
    }
}