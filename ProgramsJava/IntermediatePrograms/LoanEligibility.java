package ProgramsJava.IntermediatePrograms;

import java.util.Scanner;

public class LoanEligibility {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        System.out.print("Enter monthly salary: ");
        double salary = sc.nextDouble();

        System.out.println((age >= 21 && salary >= 25000) ? "Eligible for loan" : "Not eligible");
        sc.close();
    }
}
