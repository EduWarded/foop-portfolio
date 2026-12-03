import java.util.Scanner;

public class Oberes{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        // Input
        System.out.println("Enter FIve Numbers");
        int number1 = input.nextInt();
        int number2 = input.nextInt();
        int number3 = input.nextInt();
        int number4 = input.nextInt();
        int number5 = input.nextInt();
        
        System.out.println("Your favorite numbers are:");
        System.out.println("Number 1: " + number1);
        System.out.println("Number 2: " + number2);
        System.out.println("Number 3: " + number3);
        System.out.println("Number 4: " + number4);
        System.out.println("Number 5: " + number5);
    }
}