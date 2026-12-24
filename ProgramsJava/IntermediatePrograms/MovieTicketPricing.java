package ProgramsJava.IntermediatePrograms;

import java.util.Scanner;

public class MovieTicketPricing {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter age: ");
        int age = sc.nextInt();

        if (age < 5) {
            System.out.println("Ticket price: Free");
        } else if (age <= 12) {
            System.out.println("Ticket price: ₹100");
        } else if (age <= 59) {
            System.out.println("Ticket price: ₹200");
        } else {
            System.out.println("Ticket price: ₹120");
        }
        sc.close();
    }
    
}
