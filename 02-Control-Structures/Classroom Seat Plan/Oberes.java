 import java.util.Scanner;
 
 public class Oberes{
     public static void main(String[] args){
         Scanner input = new Scanner(System.in);
         
        //  Input
        System.out.print("Number of rows: ");
        int rows = input.nextInt();
        System.out.print("Number of seats per row: ");
        int seats = input.nextInt();
        
        // row system
        int seat = 1;
        for (int row = 1; row <= rows; row++){
            System.out.print("Row " + row + ":");
            for (int col = 1; col <= seats; col++){
            System.out.printf("%4d", seat);
            seat++;
            }
            System.out.println();
            }
            System.out.println("Total Seats: " + (seat - 1));
            input.close();
        }
     }