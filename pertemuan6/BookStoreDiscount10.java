import java.util.Scanner;
public class BookStoreDiscount10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Book type (1 = Dictionary, 2 = Novel, 3 = other):");
        int type = sc.nextInt();
        System.out.print("Number of books:");
        int quantity = sc.nextInt();
        System.out.print("Price per book:");
        double price = sc.nextDouble();

        double discount = 0;
        if (quantity > 0 && price > 0) {
            if (type == 1) {
                if (quantity > 2) {
                    discount = 12;
                } else {
                    discount = 10;
                }
            } else if (type == 2) {
                if (quantity > 3) {
                    discount = 9;
                } else {
                    discount = 8;
                }
            } else {
                if (quantity > 3) {
                    discount = 5;
                }
            }
            
            double subtotal = quantity * price;
            double discountAmount = subtotal * discount / 100;
            double total = subtotal - discountAmount;
 
            System.out.println("Discount        : " + discount + "%");
            System.out.println("Discount amount : " + discountAmount);
            System.out.println("Total to pay    : " + total);
        } else {
            System.out.println("Invalid input");
        }
    }
}
 

        