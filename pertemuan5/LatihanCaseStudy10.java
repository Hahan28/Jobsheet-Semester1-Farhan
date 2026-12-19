public class LatihanCaseStudy10 {
    public static void main(String[] args) {
        double income = 15000000; // Example income
        double tax;
        if (income <=0) {
            tax = 0;
        } else if (income >0 && income <= 60000000) {
            tax = income * 0.05; // 5% tax for income up to 5 million
        } else if (income <= 10000000) {
            tax = income * 0.10; // 10% tax for income between 5 million and 10 million
        } else {
            tax = income * 0.15; // 15% tax for income above 10 million

        }

}
