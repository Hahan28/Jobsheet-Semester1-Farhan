import java.util.Scanner;
public class NestedLabAccess10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean isActiveStudent = sc.nextBoolean();
        boolean isSanctioned = sc.nextBoolean();
        boolean hasLecturerPermit = sc.nextBoolean();
        boolean isLabAssistant = sc.nextBoolean();

        if (isActiveStudent && !isSanctioned) {
            if (hasLecturerPermit || isLabAssistant) {
                System.out.println("Laboratory access granted");
            } else {
                System.out.println("Access denied: lecturer permission or Lab Assistant status required");
            }  
        }else {  
            System.out.println("Access denied: student status does not meet requirements");
        }
        sc.close();
    }     
    
}    

