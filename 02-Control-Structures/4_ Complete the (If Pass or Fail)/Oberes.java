import java.util.Scanner;

public class Oberes{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        // Input
        System.out.print("Name: ");
        String name = input.nextLine();
        System.out.print("Grade: ");
        int grade = input.nextInt();
        
        
        // Output
        System.out.printf("%nName: %s", name);
        System.out.printf("%nGrade: %d%n", grade);
        
         if (grade >= 75) {
            System.out.println("Remarks: Passed");
            
        }
            else 
            {System.out.println("Remarks: Failed");
                
            }
        
    }
}