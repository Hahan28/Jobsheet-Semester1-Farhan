import java.util.Scanner;
public class Assignment2Selection10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Input totalCredits: ");
        int totalCredits = scanner.nextInt();

        if (totalCredits > 24) {
            System.out.println("Exceeds the limit");
        } else {
            System.out.println("KRS is valid");
        }
    }
}
