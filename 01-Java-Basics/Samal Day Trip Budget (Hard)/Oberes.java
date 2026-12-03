import java.util.Scanner;

public class Oberes{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        // Assignment
        double entrance = 150.00;
        double cottage = 1500.00;
        double boat = 30.00;
        
        // Input
        System.out.print("Name: ");
        String name = input.nextLine();
        System.out.print("Number of People: ");
        int people = input.nextInt();
        System.out.print("Travel Time(mins): ");
        int time = input.nextInt();
        System.out.print("Budget per Person: ");
        int budget = input.nextInt();
        
        // Computation
        
        int hours = time / 60;
        int minutes = time % 60;
        double cottagePer = (double)(cottage / people);
        double boatF = (double)(people * boat * 2);
        double boatFare = (double)(boat * 2);
        
        double perPerson = (double)(entrance + cottagePer + boatFare);
        
        double perP = (double)(entrance + cottagePer + boatF);
        double eFee = (double)(entrance * people);
        double total = (double)(boatF + eFee + cottage);
        boolean budgetW = perPerson <= budget;
        
        
        // Output
        System.out.println("Day Trip to \"Island Garden City of Samal\"");
        System.out.printf("%nLeader: %s", name);
        System.out.printf("%nGroup Size: %d", people);
        System.out.printf("%n%-14s%12s%n", "Item", "Amount (P)");
        System.out.printf("%-14s%12.2f%n", "Boat Fare", boatF);
        System.out.printf("%-14s%12.2f%n", "Entrance Fee", eFee);
        System.out.printf("%-14s%12.2f%n", "Cottage", cottage);
        System.out.printf("%-14s%12.2f%n", "Total", total);
        System.out.printf("%-14s%12.2f%n", "Per Person", perPerson);
        System.out.printf("Travel Time: %d hr %d min", hours, minutes);
        System.out.printf("%nWithin Budget: %b", budgetW);

    }
}