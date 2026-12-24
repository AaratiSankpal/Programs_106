package ProgramsJava.Basic_Programs;

import java.util.Scanner;

public class PassOrFail {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks: ");
        int marks = sc.nextInt();

        System.out.println(marks >= 40 ? "Pass" : "Fail");
        sc.close();
    }
    
}
