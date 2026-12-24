package ProgramsJava.IntermediatePrograms;

import java.util.Scanner;

public class ShoppingDiscount {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter bill amount (₹): ");
        double bill = sc.nextDouble();

        double discountRate = 0.0;
        if (bill >= 10000) {
            discountRate = 0.15;
        } else if (bill >= 5000) {
            discountRate = 0.10;
        } else if (bill >= 1000) {
            discountRate = 0.05;
        }

        double discount = bill * discountRate;
        double finalAmount = bill - discount;

        System.out.println("Discount: ₹" + discount);
        System.out.println("Final amount: ₹" + finalAmount);
        sc.close();
    }
    
}
