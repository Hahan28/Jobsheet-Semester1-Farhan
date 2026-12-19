import java.util.Scanner;
public class NestedThesisExam10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String message;
        System.out.print("Has the student cleared all penalties? (yes/no): ");
        String noPenalty= sc.nextLine().trim();

        System.out.print("Enter the number of guidance session with Supervisor 1: ");
        int guidanceCount1 = sc.nextInt();
        System.out.print("Enter the number of guidance session with Supervisor 2: ");
        int guidanceCount2 = sc.nextInt();

        if(noPenalty.equalsIgnoreCase("Yes")){
            if(guidanceCount1 >= 8 && guidanceCount2 >= 4){
                message = "All requirements are met. The student may register for the thesis exam.";
            } else if(guidanceCount1 < 8 && guidanceCount2 < 4){
                message = "Failed! Guidance sessions with Supervisor 1 are below 8 and Supervisor 2 are below 4";
            } else if(guidanceCount1 < 8){
                message = "Failed! Guidance sessions with Supervisor 1 have not reached 8";
            } else {
                message = "Failed! Guidance sessions with Supervisor 2 have not reached 4";
            }
        } else {
            message = "Failed! The Student still has an outstanding penalty";
        }
        System.out.println(message);
        sc.close();  
    }  
}

