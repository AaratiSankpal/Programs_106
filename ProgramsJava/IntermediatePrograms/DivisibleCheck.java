package ProgramsJava.IntermediatePrograms;

import java.util.Scanner;

public class DivisibleCheck {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        System.out.println((num % 5 == 0 && num % 11 == 0)
            ? "Divisible by both 5 and 11"
            : "Not divisible by both 5 and 11");
        sc.close();
    }
    
}
