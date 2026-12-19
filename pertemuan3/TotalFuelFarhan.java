import java.util.Scanner;
public class TotalFuelFarhan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int distance, pricePerLiter = 10000;
        double totalLiters, totalCost;
        System.out.print("Enter malang-Surabaya distance (km): ");
        distance = input.nextInt();

        totalLiters = distance / 2.0;
        totalCost = totalLiters * pricePerLiter;

        System.out.println("\n---Fuel Cost Calculation---");
        System.out.println("Total Liters : " + totalLiters + " liters");
        System.out.println("Total Cost : Rp " + totalCost);

        input.close();
    }
}

