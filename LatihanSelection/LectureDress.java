import java.util.Scanner;
public class LectureDress {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

         System.out.print("Kode Hari (1-7): ");
         int kodeHari = sc.nextInt();

         switch (kodeHari) {
            case 1:
            case 2:
            case 3:
                System.out.print("masukkan status seragam (Y/T): ");
                String statusSeragam = sc.next();
                
                if (statusSeragam.equalsIgnoreCase ("Y")) {
                    System.out.println("Kamu bisa masuk kelas");
                } else {
                    System.out.println ("Peringatan, kamu tidak bisa masuk kelas");
                }
                break;
                case 4:
                case 5:
                    System.out.println("Pakaian kasual yang rapi dan sederhana diperbolehkan");
                    break;
                case 6:
                case 7:
                    System.out.println("Tidak ada perkuliahan");
                    break;
                default:
                    System.out.println("Kode hari tidak valid");         
         }
        sc.close();

    }

}
