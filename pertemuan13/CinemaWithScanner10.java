import java.util.Scanner;

public class CinemaWithScanner10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row, col;
        String name, choice;
        int menu;
        String[][] audience = new String[4][2];

        System.out.print("Menu: (1) Input, (2) Output, (3) Exit");
        System.out.print("Input menu:");
        menu = sc.nextInt();

        switch (menu){
            case 1: 
                break;
            case 2:
                break;
            case 3:
        }

        
        while (true) {
            System.out.print("Enter name: ");
            name = sc.nextLine();
            System.out.print("Enter row: ");
            row = sc.nextInt();
            System.out.print("Enter column: ");
            col = sc.nextInt();
            sc.nextLine();

            audience[row - 1][col - 1] = name;

            System.out.print("Add another audience member? (y/n): ");
            choice = sc.nextLine();

            if (choice.equalsIgnoreCase("n")) {
                break;
            }
        }
    }
    
}
