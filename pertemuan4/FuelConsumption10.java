import java.util.Scanner;
public class FuelConsumption10 {
    public static void main(String[] args) {
        // NAME: Farhan Rizqi Ainul Yakin
        // NIM: 264107020116

        // Environment factors
        double cityRoads = 0.5;
        double highWays = 0.3;
        double mountainousAreas = 0.2;

        // Read engine capacity and daily fuel target
        Scanner input = new Scanner(System.in);
        System.out.print("Engine capacity (liters/km):");
        double engineCapacity = input.nextDouble();
        System.out.print("Daily fuel target (liters):");
        double dailyFuelTarget = input.nextDouble();

        // Segments 1 City Roads
        System.out.print("City road speed (km/h):");
        double speed1 = input.nextDouble();
        System.out.print("City road duration (hours):");
        double duration1 = input.nextDouble();

        // Segments 2 Highways
        System.out.print("Highway speed (km/h):");
        double speed2 = input.nextDouble();
        System.out.print("Highway duration (hours):");
        double duration2 = input.nextDouble();

        //Segments 3 Mountainous Areas
        System.out.print("Mountainous area speed (km/h):");
        double speed3 = input.nextDouble();
        System.out.print("Mountainous area duration (hours):");
        double duration3 = input.nextDouble();

        // Calculate distance traveled in each environment
        double distance1 = speed1 * duration1;
        double distance2 = speed2 * duration2;
        double distance3 = speed3 * duration3;

        // Calculate fuel consumption in each environment
        double cityRoadsDistance = distance1/100 * engineCapacity * cityRoads;
        double highWaysDistance = distance2/100 * engineCapacity * highWays;
        double mountainousAreasDistance = distance3/100 * engineCapacity * mountainousAreas;

        //Calculate total distance and total fuel consumption
        double totalDistance = distance1 + distance2 + distance3;
        double totalFuel = cityRoadsDistance + highWaysDistance + mountainousAreasDistance;

        //Calculate the average fuel consumption
        double averageFuelConsumption = totalFuel / totalDistance;

        //Calculate the presentage of fuel consumption 
        double presentage = (totalFuel / dailyFuelTarget) * 100;

        // Display results
        System.out.println("=======RESULTS=======");
        System.out.println("City road fuel consumption: " + cityRoadsDistance + " liters");
        System.out.println("Highway fuel consumption: " + highWaysDistance + " liters");
        System.out.println("Mountainous area fuel consumption: " + mountainousAreasDistance + " liters");
        System.out.println("Total fuel consumption:" + totalFuel + " liters"); 
        System.out.println("Average fuel per km: " + averageFuelConsumption + " liters/km");
        System.out.println("Daily target consumed: " + presentage + "%");

      
    }
    
}
