import java.util.Scanner;
public class Triangle10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //variable declaration
        int base, height;
        float area;
        //gift the input to the user
        System.out.print("Input base; ");
        base =sc.nextInt();
        System.out.print("Input height; ");
        height = sc.nextInt();
        sc.close();
        //calculate the area of the triangle
        area = base * height / 2.0F;
        //show the output
        System.out.println("Area of the triangle is: " + area);
        
    }
}
