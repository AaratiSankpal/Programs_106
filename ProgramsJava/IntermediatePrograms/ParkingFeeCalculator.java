package ProgramsJava.IntermediatePrograms;

import java.util.Scanner;

public class ParkingFeeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter parking hours: ");
        int hours = sc.nextInt();

        int fee;
        if (hours <= 2) {
            fee = 30;
        } else if (hours <= 5) {
            fee = 60;
        } else {
            fee = 100;
        }

        System.out.println("Parking fee: ₹" + fee);
        sc.close();
    }
    
}
