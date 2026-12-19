import java.util.Scanner;
public class AssignmentParking10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter parking duration (hours): ");
        int parkingDuration = scanner.nextInt();
        int rate;

        if (parkingDuration <= 2) {
            rate = 2000;
        } else {
            rate = 2000 + (parkingDuration - 2) * 1000;
        }
        System.out.println("Parking rate: Rp" + rate);
    }
}
