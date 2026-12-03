import java.util.Scanner;

public class Oberes{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        // Input
        char type = input.next().charAt(0);
        
        // Constants
        final double DISCOUNT = 0.2;
        final double FARE = 13.00;
        
        // Output
        double total;
        if (type == 'S') {
            System.out.println("Passenger: Student");
            total = FARE - FARE * DISCOUNT;
        }   
            else if (type == 'C') {
            System.out.println("Passenger: Senior Citizen");
            total = FARE - FARE * DISCOUNT;
        }
            else if (type == 'P') {
            System.out.println("Passenger: PWD");
            total = FARE - FARE * DISCOUNT;
        }
            else {
            System.out.println("Passenger: Regular");
            total = FARE;    
        }
            
        System.out.printf("Fare: P%.2f", total);
    }
}