import java.util.Scanner;

public class Oberes{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        // Input
        System.out.print("Exercise Name: ");
        String name = input.nextLine();
        System.out.print("Number of Sets: ");
        int sets = input.nextInt();
        System.out.print("Number of Reps: ");
        int reps = input.nextInt();
        
        // Counter
        System.out.printf("%nExercise: %s%n", name);
        int totalReps = 0;
        int rep;
        for (int set = 1; set <= sets; set++){
            System.out.print("Set " + set + ":");
            for (rep = 1; rep <= reps; rep++){
            System.out.print(" " + rep);
            }
            System.out.println();
            totalReps += reps;
        }
        System.out.printf("Total Reps: %d", totalReps);
    }
}