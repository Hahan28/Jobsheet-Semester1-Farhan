import java.util.Scanner;

public class TotalFluentFarhan {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        int motorPrice, downPayment, loanDuration, remainingLoan;
        double totalInterest, totalDebt, monthlyinstallment;

        System.out.print("Enter motorcycle price (Rp): ");
        motorPrice = input.nextInt();
        System.out.print("Enter down payment (Rp): ");
        downPayment = input.nextInt();
        System.out.print("Enter loan duration (months); ");
        loanDuration = input.nextInt();
        remainingLoan = motorPrice - downPayment;
        totalInterest = 0.01 * remainingLoan * loanDuration;
        totalDebt = remainingLoan + totalInterest;
        monthlyinstallment = totalDebt / loanDuration;

        System.out.println("\n---Motorcycle Credit Details---");
        System.out.println("Remaining Loan: Rp " + remainingLoan);
        System.out.println("Total Interest: Rp " + totalInterest);
        System.out.println("Total Debt: Rp " + totalDebt);
        System.out.println("Installment/Month: Rp " + monthlyinstallment);

        input.close();
    }
}
