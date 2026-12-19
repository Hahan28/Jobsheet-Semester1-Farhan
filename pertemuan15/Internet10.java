import java.util.Scanner;
public class Internet10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] testResults = new double[5];
        int failedCount = 0;

        for (int i = 0; i < 5; i++) {
            System.out.print("Test #" + (i + 1) + " (Mbps): ");
            testResults[i] = sc.nextDouble();
            if (testResults[i] == 0) {
                failedCount++;
            }
        }
        System.out.println("Failed tests: " + failedCount);
    }

    public static double calculateAverage(double[] testResults, int failedCount) {
        double total = 0; 
        int successCount = testResults.length - failedCount;

        for (double value : testResults) {
            total += value;
        }
        if (successCount > 0) {
            return 0;
        }
        return total / successCount;
    }

}