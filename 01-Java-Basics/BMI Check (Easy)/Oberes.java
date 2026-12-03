import java.util.Scanner;

public class Oberes{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        //Input//
        //Name//
        // System.out.print("Enter Name: ");
        String name = input.nextLine();
        //Weight//
        // System.out.print("Enter Weight(kg): ");
        double weight = input.nextDouble();
        //Height//
        // System.out.print("Enter Height(cm): ");
        double height = input.nextDouble();
        
        //Compute//
        double heightM = height * 0.01;
        double bmi = weight / (heightM * heightM);
        boolean normal = bmi >= 18.5 && bmi < 25.0;
        
        //Output//
        //Name//
        System.out.printf("Name: %s", name);
        //Weight//
        System.out.printf("%nWeight: %.2f kg", weight);
        //Height//
        System.out.printf("%nHeight: %.2f m", heightM);
        //BMI//
        System.out.printf("%nBMI: %.2f", bmi);
        //Normal BMI//
        System.out.printf("%nNormal BMI: %b", normal);
        
    }
}