import java.util.Scanner;

public class StudiKasus210 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String studentName, activityType;
        String status, reason;
        int rank, pkmStatus, docs;
        int missing = 0;

        System.out.print("Enter student name: ");
        studentName = sc.nextLine().trim();
        System.out.print("Enter type of activity (BELMAWA/BAKORMA/Mandiri/PKM/Lainnya): ");
        activityType = sc.nextLine().trim();

        boolean isCompetition = activityType.equalsIgnoreCase("BELMAWA")
                || activityType.equalsIgnoreCase("BAKORMA")
                || activityType.equalsIgnoreCase("Mandiri");
        boolean isPKM = activityType.equalsIgnoreCase("PKM");

        if (isCompetition) {
            System.out.print("Enter competition rank (1/2/3, 0 if not a winner): ");
            rank = sc.nextInt();

            if (rank >= 1 && rank <= 3) {
                System.out.print("Enter number of documents uploaded (0-4): ");
                docs = sc.nextInt();

                if (docs == 4) {
                    status = "ELIGIBLE";
                    reason = "Winner (rank " + rank + ") and all 4 documents are complete.";
                } else {
                    missing = 4 - docs;
                    status = "NOT ELIGIBLE";
                    reason = "Winner (rank " + rank + ") but the documents are incomplete.";
                }
            } else {
                status = "NOT ELIGIBLE";
                reason = "Only 1st, 2nd, or 3rd place winners receive award funds.";
            }

        } else if (isPKM) {
            System.out.print("Enter PKM funding status (1 = approved, 0 = not approved): ");
            pkmStatus = sc.nextInt();

            if (pkmStatus == 1) {
                System.out.print("Enter number of documents uploaded (0-4): ");
                docs = sc.nextInt();

                if (docs == 4) {
                    status = "ELIGIBLE";
                    reason = "PKM proposal is approved for funding and all 4 documents are complete.";
                } else {
                    missing = 4 - docs;
                    status = "NOT ELIGIBLE";
                    reason = "PKM proposal is approved but the documents are incomplete.";
                }
            } else {
                status = "NOT ELIGIBLE";
                reason = "PKM proposal is not approved for funding.";
            }

        } else {
            status = "NOT ELIGIBLE";
            reason = "Activities outside competitions and PKM do not receive award funds.";
        }

        System.out.println();
        System.out.println("===== Award Fund Status =====");
        System.out.println("Student name : " + studentName);
        System.out.println("Activity     : " + activityType);
        System.out.println("Status       : " + status);
        System.out.println("Reason       : " + reason);
        if (missing > 0) {
            System.out.println("Missing documents : " + missing);
        }

        sc.close();
    }
}
