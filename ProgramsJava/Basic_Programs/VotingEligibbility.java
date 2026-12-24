package ProgramsJava.Basic_Programs;

import java.util.Scanner;

public class VotingEligibbility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter age: ");
        int age = sc.nextInt();

        System.out.println(age >= 18 ? "Eligible to vote" : "Not eligible to vote");
        sc.close();
    }
    
}
