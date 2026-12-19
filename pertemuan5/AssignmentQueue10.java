import java.util.Scanner;
public class AssignmentQueue10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter service code: ");
        int serviceCode = scanner.nextInt();

        switch (serviceCode) {
            case 1:
                System.out.println("Diploma Legalization - Counter A");
                break;
            case 2:
                System.out.println("Active Study Certificate - Counter B");
                break;
            case 3:
                System.out.println("UKT Payment - Counter C");
                break;
            case 4:
                System.out.println("Academic Leave Application - Counter D");
                break;
            default:
                System.out.println("Service code is not available");
        }
    }
}