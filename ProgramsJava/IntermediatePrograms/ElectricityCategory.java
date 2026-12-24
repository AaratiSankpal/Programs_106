package ProgramsJava.IntermediatePrograms;

import java.util.Scanner;

public class ElectricityCategory {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter units: ");
        int units = sc.nextInt();

        if (units <= 100) System.out.println("Low consumption");
        else if (units <= 300) System.out.println("Moderate consumption");
        else System.out.println("High consumption");
        sc.close();
    }


}
