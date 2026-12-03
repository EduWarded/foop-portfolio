import java.util.Scanner;

public class Oberes{
    public static void main(String[] args){
        //Input//
        Scanner input = new Scanner(System.in);
        //Name//
        System.out.print("Name: ");
        String name = input.nextLine();
        //Written Work//
        System.out.print("Written Work: ");
        double written = input.nextDouble();
        //Performance Task//
        System.out.print("Performance Task: ");
        double performance = input.nextDouble();
        
        //Output//
        //Name//
        System.out.printf("Name: %s", name);
        //Written Work//
        System.out.printf("%nWritten Work: %.2f", written);
        //Performance Task//
        System.out.printf("%nPerformance Task: %.2f", performance);
        //Grade Before Exam//
        double gradeBefore = (written * 0.20) + (performance * 0.50);
        System.out.printf("%nGrade Before Exam: %.2f", gradeBefore);
        //Exam Score Needed//
        double examScore = (75 - gradeBefore) / 0.30;
        System.out.printf("%nExam Score Needed: %.2f", examScore);
        //Highest possible Grade//
        double highest = (100 * 0.30) + gradeBefore;
        System.out.printf("%nHighest Possible Grade: %.2f", highest);
        
    }
}