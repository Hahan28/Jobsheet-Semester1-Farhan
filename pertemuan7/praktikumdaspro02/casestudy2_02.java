import java.util.Scanner;
public class casestudy2_02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name;
        String activity;
        int doc_up;
        int com_rank;
        int pkm_fund;
        int max_doc = 4;
        int doc_need;
        System.out.println("input name\t: ");
        name =sc.nextLine().toUpperCase().trim();
        System.out.println("input activity (BELMAWA/BAKORMA/Mandiri/PKM/OTHER)\t: ");
        activity=sc.nextLine().toUpperCase().trim();
        if (null == activity){
            System.out.println("sorry you cannot get the fund");
        } else switch (activity) {
            case "BELMAWA":
            case "BAKORMA":
            case "MANDIRI":
                System.out.println("rank\t: ");
                com_rank = sc.nextInt();
                if (com_rank > 0 && com_rank <= 3){
                    System.out.println("how many document uploaded\t: ");
                    doc_up=sc.nextInt();
                    if (doc_up == max_doc){
                        System.out.println("document complete");
                    } else if (doc_up < max_doc){
                        doc_need = max_doc - doc_up;
                        System.out.println("document need "+doc_need);
                    } else {}
                } else{
                    System.out.println("sorry but you cannotget the fund");
                }   break;
            case "PKM":
                System.out.println("are you approved? (1/0)\t: ");
                pkm_fund = sc.nextInt();
                if (pkm_fund == 1){
                    System.out.println("how many document uploaded\t: ");
                    doc_up=sc.nextInt();
                    if (doc_up == max_doc){
                        System.out.println("document complete");
                    } else if (doc_up < max_doc){
                        doc_need = max_doc - doc_up;
                        System.out.println("document need "+doc_need);
                    }
                } else {
                    System.out.println("you are not approved");
                }   break;
            default:
                System.out.println("sorry you cannot get the fund");
                break;
        }
    }
}