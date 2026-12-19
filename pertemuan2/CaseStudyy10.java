import java.util.Scanner;

public class CaseStudyy10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // variable declaration
        double width, length, diameter, sideLength;
        double landArea, radius, circleArea, squareArea, grassArea;

        // dynamic inputs
        System.out.print("Input land width: ");
        width = sc.nextDouble();
        System.out.print("Input land length: ");
        length = sc.nextDouble();
        System.out.print("Input pond diameter: ");
        diameter = sc.nextDouble();
        System.out.print("Input square pond side length: ");
        sideLength = sc.nextDouble();

        // calculate the area
        landArea = width * length;
        radius = diameter / 2;
        circleArea = Math.PI * radius * radius;
        squareArea = sideLength * sideLength;
        grassArea = landArea - circleArea - squareArea;

        // show the output
         System.out.println("Total area of land planted with grass: "
                 + grassArea + " m²");
    }
}
