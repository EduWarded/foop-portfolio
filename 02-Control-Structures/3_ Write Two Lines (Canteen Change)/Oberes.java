import java.util.Scanner;

public class Oberes{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        // Input
        System.out.print("Price: ");
        double price = input.nextDouble();
        System.out.print("Quantity: ");
        double quantity = input.nextDouble();
        System.out.print("Cash: ");
        double cash = input.nextDouble();
        
        // Computations
        double total = price * quantity;
        double change = cash - total;
        
        // Output
        System.out.printf("%nTotal: P%.2f", total);
        System.out.printf("%nCash: P%.2f", cash);
        System.out.printf("%nChange: P%.2f", change);
    }
}