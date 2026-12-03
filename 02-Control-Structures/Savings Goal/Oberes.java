import java.util.Scanner;

public class Oberes{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        // Input
        System.out.print("Enter Item Name: ");
        String item = input.nextLine();
        System.out.print("Enter Price: ");
        double price = input.nextDouble();
        System.out.print("Amount Saved Per Week: ");
        double saved = input.nextDouble();
        
        // Computations
        double total = 0;
        int i = 0;
        while (total < price){
            i++;
            total += saved;
            System.out.printf("Week %d: P%.2f%n", i, total);
            
        };
        double extra = total - price;
        
        // Output
        System.out.println("Item: " + item);
        System.out.println("Weeks Needed: " + i);
        System.out.printf("Extra Money: P%.2f", extra);
        
    }
}