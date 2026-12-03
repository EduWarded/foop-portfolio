import java.util.Scanner;

public class Oberes{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        // Input
        System.out.print("Name: ");
        String name = input.nextLine();
        System.out.print("Weekly Allowance: ");
        double allowance = input.nextDouble();
        
        // Computations
        double daily = allowance / 5;
        
        // Output
        System.out.printf("%nName: %s", name);
        System.out.printf("%nWeekly Allowance: P%.2f", allowance);
        System.out.printf("%nDaily Allowance: P%.2f", daily);
    }
}