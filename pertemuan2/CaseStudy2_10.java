import java.util.Scanner;

public class CaseStudy2_10 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // variable declaration
        int basicSalary, childAllowance, numberOfChildren;
        int totalAllowance, pension, netSalary;

        // input from the user
        System.out.print("Input basic salary: ");
        basicSalary = sc.nextInt();

        System.out.print("Input child allowance: ");
        childAllowance = sc.nextInt();

        System.out.print("Input number of children: ");
        numberOfChildren = sc.nextInt();

        // calculate the salary
        totalAllowance = childAllowance * numberOfChildren;
        pension = basicSalary * 5 / 100;
        netSalary = basicSalary + totalAllowance - pension;

        // show the output
        System.out.println("Net monthly salary = Rp" + netSalary);

        sc.close();
    }
}