import java.util.Scanner;

public class Assignment01 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int students = 5;
        double sum = 0;
        double highest = 0;
        double lowest = 100;
        double[] scores = new double[students];

        for (int i = 0; i < scores.length; i++) {
            scores[i] = input.nextDouble();
            sum += scores[i];
            if (scores[i] > highest) {
                highest = scores[i];
            }
            if (scores[i] < lowest) {
                lowest = scores[i];
            }
        }

        double average = sum / scores.length;
        System.out.println("Average score: " + average);
        System.out.println("Highest score: " + highest);
        System.out.println("Lowest score: " + lowest);
        System.out.println("Scores[0]: " + scores[0]);

        for (int i = 0; i < scores.length; i++) {
            if (scores[i] >= 60) {
                System.out.println("Student " + (i + 1) + ": Pass");
            } else {
                System.out.println("Student " + (i + 1) + ": Fail");
            }
        }
    }
}