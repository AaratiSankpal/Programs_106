package ProgramsJava.IntermediatePrograms;

import java.util.Scanner;

public class PerformanceEvaluation {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter performance score (0-100): ");
        int score = sc.nextInt();

        if (score >= 90 && score <= 100) {
            System.out.println("Rating: Excellent");
        } else if (score >= 75 && score <= 89) {
            System.out.println("Rating: Very Good");
        } else if (score >= 60 && score <= 74) {
            System.out.println("Rating: Good");
        } else if (score >= 40 && score <= 59) {
            System.out.println("Rating: Average");
        } else if (score >= 0 && score < 40) {
            System.out.println("Rating: Needs Improvement");
        } else {
            System.out.println("Invalid score");
        }
        sc.close();
    }
    
}
