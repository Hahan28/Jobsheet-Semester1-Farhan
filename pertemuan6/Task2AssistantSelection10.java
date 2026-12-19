import java.util.Scanner;
public class Task2AssistantSelection10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Is the student active? (1 = yes, 0 = no): ");
        int active = sc.nextInt();
        System.out.print("Under academic sanction? (1 = yes, 0 = no): ");
        int sanction = sc.nextInt();
        System.out.print("Basic Programming grade: ");
        double grade = sc.nextDouble();
        System.out.print("Has programming competency certificate? (1 = yes, 0 = no): ");
        int certificate = sc.nextInt();

        System.out.println();

        // Stage 1: active AND not under academic sanction
        if (active == 1 && sanction == 0) {

            // Stage 2: grade at least 80 OR has a certificate
            if (grade >= 80 || certificate == 1) {

                // Stage 3: interview
                System.out.print("Interview score: ");
                double interview = sc.nextDouble();

                if (interview >= 75) {
                    System.out.println("Result: ACCEPTED as lab assistant.");
                } else {
                    System.out.println("Result: REJECTED. Interview score is below 75.");
                }
            } else {
                System.out.println("Result: REJECTED. Basic Programming grade is below 80 and no certificate.");
            }
        } else {
            System.out.println("Result: REJECTED.");
            if (active == 0) {
                System.out.println("Reason: the student is not active.");
            }
            if (sanction == 1) {
                System.out.println("Reason: the student is under academic sanction.");
            }
        }
    }
}
