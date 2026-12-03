import java.util.Scanner;

public class Oberes{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        // input
        System.out.print("How many grades will you input? ");
        int many = input.nextInt();
        
        int pass = 0;
        int fail = 0;
        for (int i = 1; i <= many; i++){
            System.out.print("Enter grade " + i + ": ");
            int grade = input.nextInt();
            if (grade >= 75){
                pass++;
            }
            else {
                fail++;
            }
        }
        System.out.println("Results:");
        System.out.println("Pass: " + pass);
        System.out.println("Fail: " + fail);
    }
}