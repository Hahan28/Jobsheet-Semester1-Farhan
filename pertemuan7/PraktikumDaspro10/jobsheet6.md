# Jobsheet 6: Case Study: Selection Structures with Git and GitHub

## Objective

* Solve case studies using basic and nested selection structures.
* Save and submit work using Git and GitHub through Visual Studio Code.
* Collaborate with classmates using GitHub repositories.

---

### Practicum

#### Initial Setup & Experiment 1

1. **Git Identity Setup**: Git global parameters were configured using the terminal with the following commands:
   ```bash
   git config --global user.name "user-name"
   git config --global user.email "user-email"
   ```
2. **Repository Creation**: Created a public repository named `PraktikumDaspro10` on GitHub without an initial README file, cloned it locally via VS Code, created `README.md`, staged the changes, and published the branch to GitHub.

---

#### Experiment 2: Case Study 1 — Basic Selection

1. **Flowchart Implementation**: The program calculates the total price for coffee purchases, applies a 10% discount if the total exceeds or equals Rp100,000, and verifies whether the provided payment is sufficient to calculate change or report a deficit.
2. **Source Code (`StudiKasus110.java`)**:

```java
import java.util.Scanner;
public class StudiKasus110 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int pricePerCup = 18000;
        int cupCount, amountPaid;
        int totalPrice, discount, totalPayment;
        int change, shortage;

        System.out.print("Enter the number of cups: ");
        cupCount = sc.nextInt();
        System.out.print("Enter the amount paid: ");
        amountPaid = sc.nextInt();
        totalPrice = cupCount * pricePerCup;
        discount = 0;

        if (totalPrice >= 100000) {
            discount = totalPrice * 10 / 100;
        }

        totalPayment = totalPrice - discount;

        System.out.println("Total price   : Rp" + totalPrice);
        System.out.println("Discount      : Rp" + discount);
        System.out.println("Total payment : Rp" + totalPayment);

        if (amountPaid >= totalPayment) {
            change = amountPaid - totalPayment;
            System.out.println("Change        : Rp" + change);
        } else {
            shortage = totalPayment - amountPaid;
            System.out.println("Insufficient money, short by Rp" + shortage);
        }

        sc.close();
    }
}
```

3. **Git Commit Log**:
   * Commit 1: `SK1: input and variable declaration`
   * Commit 2: `SK1: discount and change logic`

---

#### Experiment 3: Case Study 2 — Nested Selection

1. **Selection Logic Analysis**: The decision tree uses nested `if-else` structures (maximum 3 levels deep) to evaluate student award eligibility. It first checks document completeness ($\text{documents} = 4$). If documents are complete, it checks the activity type (`BELMAWA`/`BAKORMA`/`MANDIRI` vs `PKM` vs `LAINNYA`), followed by specific criteria (competition rank $1-3$ or PKM funding status $1$).

2. **Source Code (`StudiKasus210.java`)**:

```java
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
```

3. **Git Commit Log**:
   * Commit 1: `SK2: competition branch`
   * Commit 2: `SK2: PKM and other branches`

---

#### Experiment 4: Cross-Testing Results

The repository was shared with classmate collaborator for cross-testing execution.

### Test Results for Case Study 2 by Athaaullah Dhiyaaul Haq

Test Results for Case Study 2 by Athaaullah dhiyaaul haq
| No | Type | Documents | Rank/Funding | Output | Correct? |
|----|------|-----------|--------------|---------|----------|
| 1 | BAKORMA | 3 | 1 | Winner (rank 1) but the documents are incomplete| Yes |
|2|Mandiri|4|0|Only 1st, 2nd, or 3rd place winners receive award funds.|Yes|
|3|PKM|4|1|PKM proposal is approved for funding and all 4 documents are complete.|Yes|
|4|Other|4|0|Activities outside competitions and PKM do not receive award funds.|Yes|S

---

## repo
[jobsheet-repo](https://github.com/Hahan28/PraktikumDaspro10.git)