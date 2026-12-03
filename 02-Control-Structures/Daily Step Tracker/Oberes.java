import java.util.Scanner;

public class Oberes{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        int total = 0;
        int dayD = 0;
        int goalDays = 0;
        final int GOAL = 10000;
        
        // Input
        System.out.print("Number of Days: ");
        int days = input.nextInt();
        for (int day = 1; day <= days; day++){
            dayD = input.nextInt();
       
        System.out.println("Day " + day + ": " + dayD + " steps");
            total += dayD;
            if (dayD >= GOAL){
                goalDays++;
            }
            
            };
            
        // Computations
        double ave = (double) total / days;

            
        // Output
        System.out.println("Total Steps: " + total);
        System.out.printf("Average Steps: %.2f%n", ave);
        System.out.println("Days Goal Reached : " + goalDays);
            
        
    }
}