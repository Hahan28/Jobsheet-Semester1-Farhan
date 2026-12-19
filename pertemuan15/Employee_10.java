import java.util.Scanner;
public class Employee_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Scanner scl = new Scanner(System.in);

        System.out.print("input number of employees: ");
        int numberOfEmployees = sc.nextInt();
        int[][] hours = new int(numberOfEmployees)[5];
        int[] dayTotals = new int[5];

        for(int e = 0, e<numberOfEmployees; e++){
            System.out.print("input name: ");
            String name = scl.nextLine();
            int totalHours = 0;
            for(int d=0;d<5;d++) {
                int h=0;
                while(true) {
                    System.out.print("Working hour for day "+(d+1)+":");
                    h = sc.nextInt();
                    if(h<0||h>12) {
                        System.out.println("Invalid input");
                    }else{
                        break;
                    }
                }
                hours[e][d] = h;
                totalHours = totalHours+h;
                dayTotals[d] = dayTotals[d]+h;
            }

        }

    }
    static int findMaxHours
    
}
