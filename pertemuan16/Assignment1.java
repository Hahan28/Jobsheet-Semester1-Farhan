import java.util.Scanner;
public class Assignment1 {
    static int sumEvenRecursive(int n) {
        if (n == 0) {                         
            return 0;
        } else {
            return 2 * n + sumEvenRecursive(n - 1);   
        }
    }

    static int sumEvenIterative(int n) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            total += 2 * i;
        }
        return total;
    }

    static String series(int n) {
        String s = "";
        for (int i = 1; i <= n; i++) {
            s += 2 * i;
            if (i < n) {
                s += " + ";
            }
        }
        return s;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();

        System.out.println();
        System.out.println("Recursive:");
        System.out.println(series(n) + " = " + sumEvenRecursive(n));

        System.out.println();
        System.out.println("Iterative:");
        System.out.println(series(n) + " = " + sumEvenIterative(n));

        System.out.println();
        if (sumEvenRecursive(n) == sumEvenIterative(n)) {
            System.out.println("Both results are the same.");
        } else {
            System.out.println("The results are different.");
        }
        sc.close();
    }
}
