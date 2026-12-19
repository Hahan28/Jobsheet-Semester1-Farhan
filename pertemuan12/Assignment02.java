import java.util.Scanner;

public class Assignment02 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] menu = {"Fried Rice", "Fried Noodles", "Toast", "French Fries",
                         "Pulled Tea", "Cappuccino", "Chocolate Ice"};
        int[] prices = {15000, 13000, 10000, 12000, 8000, 18000, 20000};

        System.out.println("=== CAMPUS CAFE MENU ===");
        for (int i = 0; i < menu.length; i++) {
            System.out.println((i + 1) + ". " + menu[i] + " - Rp" + prices[i]);
        }

        // Fitur 1: cari menu (linear search)
        System.out.print("\nSearch menu: ");
        String keyword = input.nextLine();
        int found = -1;                          // -1 artinya belum ketemu
        for (int i = 0; i < menu.length; i++) {
            if (menu[i].equalsIgnoreCase(keyword)) {
                found = i;                       // simpan posisinya
                break;                           // sudah ketemu, berhenti
            }
        }
        if (found != -1) {
            System.out.println(menu[found] + " costs Rp" + prices[found]);
        } else {
            System.out.println("Menu item is not available.");
        }

        // Fitur 2: pesan
        System.out.print("\nNumber of items to order: ");
        int count = Integer.parseInt(input.nextLine());
        String[] orders = new String[count];
        int[] orderPrices = new int[count];
        int total = 0;

        for (int n = 0; n < count; n++) {
            int index = -1;
            while (index == -1) {                // ulangi sampai valid
                System.out.print("Item " + (n + 1) + ": ");
                String name = input.nextLine();
                for (int i = 0; i < menu.length; i++) {   // linear search lagi
                    if (menu[i].equalsIgnoreCase(name)) {
                        index = i;
                        break;
                    }
                }
                if (index == -1) {
                    System.out.println("Menu item is not available, try again.");
                }
            }
            orders[n] = menu[index];
            orderPrices[n] = prices[index];
            total += prices[index];
        }

        System.out.println("\n=== ORDER LIST ===");
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + orders[i] + " - Rp" + orderPrices[i]);
        }
        System.out.println("-------------------------");
        System.out.println("Total: Rp" + total);

        input.close();
    }
}
