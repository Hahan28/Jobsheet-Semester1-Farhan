import java.util.Scanner;
public class FinalDrinkPrice10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

    // Declare variables
        String orderTime, temperature;
        int basePrice = 0;
        int discountPercent = 0;
        int discountAmount, totalPayment;

    // Prompt user for input
        System.out.print("Enter time (morning/afternoon/evening): ");
        orderTime = sc.nextLine().trim();
        System.out.print("Enter drink temperature (hot/cold): ");
        temperature = sc.nextLine().trim();

    // Validate input
        boolean validTime = orderTime.equalsIgnoreCase("morning") 
        || orderTime.equalsIgnoreCase("afternoon") 
        || orderTime.equalsIgnoreCase("evening");
        boolean validTemp = temperature.equalsIgnoreCase("hot")
                || temperature.equalsIgnoreCase("cold");

    // Calculate base price and discount
     if (validTime && validTemp) {
            boolean isHot = temperature.equalsIgnoreCase("hot");

            if (orderTime.equalsIgnoreCase("morning")) {
                if (isHot) {
                    basePrice = 15000;
                    discountPercent = 10;
                } else {
                    basePrice = 18000;
                    discountPercent = 0;
                }
            } else if (orderTime.equalsIgnoreCase("afternoon")) {
                if (isHot) {
                    basePrice = 20000;
                } else {
                    basePrice = 22000;
                }
                discountPercent = 5;
            } else {
                if (isHot) {
                    basePrice = 17000;
                    discountPercent = 0;
                } else {
                    basePrice = 19000;
                    discountPercent = 15;
                }
            }

            discountAmount = basePrice * discountPercent / 100;
            totalPayment = basePrice - discountAmount;

            System.out.println("Base price: " + basePrice);
            System.out.println("Discount: " + discountPercent + "% (" + discountAmount + ")");
            System.out.println("Total payment: " + totalPayment);
        } else {
            System.out.println("Invalid input. Please make sure time = (morning/afternoon/evening) and temperature = (hot/cold).");
        }
        sc.close();
    }
}
      