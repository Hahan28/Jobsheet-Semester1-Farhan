import java.util.Scanner;
public class Scholarship10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double gpa;
        int parentIncome;

        System.out.print("Enter your GPA: ");
        gpa = sc.nextDouble();

        if (gpa >= 3.5) {
            System.out.print("Enter your parent's income: ");
            parentIncome = sc.nextInt();
            if (parentIncome < 3000000) {
                System.out.print("You get full scholarship");
            } else if (parentIncome >= 3000000 && parentIncome <= 5000000) {
                System.out.print("You get 50% scholarship");
            } else {
                System.out.print("No scholarship: income too high");
            }
        } else {
            System.out.print("No scholarship: GPA too low");
        }
        sc.close();
    }
    
}
