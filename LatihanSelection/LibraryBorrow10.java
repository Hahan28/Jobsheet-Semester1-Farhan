import java.util.Scanner;
public class LibraryBorrow10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean isActivemember;
        int borrowedBooks;

        System.out.print("Are you an active member? (true/false): ");
        isActivemember = sc.nextBoolean();

        if (isActivemember) {
            System.out.print("How many books have you borrowed? ");
            borrowedBooks = sc.nextInt();

            if (borrowedBooks < 3) {
                System.out.println("You can borrow more books.");
            } else {
                System.out.println("You have reached the borrowing limit.");
            }
        } else {
            System.out.println("You are not an active member. Please activate your membership.");
                   
        }
        sc.close(); 
    }
    
}
