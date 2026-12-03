import java.util.Scanner;

public class Oberes{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        // Input
        System.out.println("Enter Strarting Balance: ");
        double start = input.nextDouble();
        int choice = 0;
        // Calculations
        while (choice != 4){
        choice = input.nextInt();
        switch (choice){
        case 1:
            // System.out.print("Amount: ");
            double cashIn = input.nextDouble();
            start += cashIn;
            System.out.printf("Cash In: P%.2f | Balance: P%.2f%n", cashIn, start);
            break;
        case 2:
            // System.out.print("Amount: ");
            double pay = input.nextDouble();
            if (pay > start){
                System.out.printf("Payment declined. Not enough balance.%n");
            }
            else {
                start -= pay;
                System.out.printf("Payment: P%.2f | Balance: P%.2f%n", pay, start);
            }
            break;
            
        case 3:
            System.out.printf("Balance: P%.2f%n", start);
            break;
            
        case 4:
            System.out.printf("Thank you!%n");
            System.out.printf("Final Balance: P%.2f%n", start);
            break;
        
        default:
            System.out.println("Invalid choice.");
            break;
        }
        }
        
       
    }
}