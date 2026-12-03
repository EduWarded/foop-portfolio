import java.util.Scanner;

public class Oberes{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        // Constants
        final double PRICE = 15.00;
        final int EACH_DAY = 120;
        int sold = 0;
        double sales = 0;
        int soldOut = 0;
        int total = 0;
        
        // Input
        System.out.print("Number of School Days: ");
        int days = input.nextInt();
        for (int i = 1; i <= days; i++){
            sold = input.nextInt();
        System.out.println("Day " + i + ": " + sold + " pieces");
            total += sold;
        if (sold >= EACH_DAY){
            soldOut++;
        }
            sales += (double) sold * PRICE;
        };
        
        // Computations
        double ave = (double) total / days;
        
        // Output
        System.out.println("Total Pieces: " + total);
        System.out.printf("Total Sales: P%.2f%n", sales);
        System.out.printf("Average per Day: %.2f%n", ave);
        System.out.println("Sold-Out Days: " + soldOut);
        
        
    }
}