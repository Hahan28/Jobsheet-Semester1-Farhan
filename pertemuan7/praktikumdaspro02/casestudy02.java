import java.util.Scanner;
public class casestudy02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int price_cup = 18000;
        int cup_amount, pay, discount, total_pay;
        int money_return, money_less;
        System.out.println("how many cup do you want to buy\t: ");
        cup_amount = Integer.parseInt(sc.nextLine().trim());
        System.out.println("pay up\t: ");
        pay = Integer.parseInt(sc.nextLine().trim());
        int total_price; 
        total_price = cup_amount * price_cup;
        discount = 0;
        if (total_price >= 100000){
            discount = total_price * 10 / 100;
        }
        total_pay = total_price - discount;
        System.out.println("the total price is\t: " + total_price);
        System.out.println("the total discount is\t: " + discount);
        System.out.println("the total pay is\t: "+ total_pay);
        if (pay>=total_pay){
            money_return = pay - total_pay;
            System.out.println("money return\t: "+money_return);
        } else{
            money_less = total_pay-pay;
            System.out.println("not enough money, need\t: "+money_less);
        }
        sc.close();
    }
}
