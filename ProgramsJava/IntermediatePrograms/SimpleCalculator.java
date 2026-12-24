package ProgramsJava.IntermediatePrograms;

import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a = sc.nextDouble();
        char op = sc.next().charAt(0);
        double b = sc.nextDouble();

        switch (op) {
            case '+' -> System.out.println("Result: " + (a + b));
            case '-' -> System.out.println("Result: " + (a - b));
            case '*' -> System.out.println("Result: " + (a * b));
            case '/' -> System.out.println(b != 0 ? "Result: " + (a / b) : "Cannot divide by zero");
            default -> System.out.println("Invalid operator");
        }
        sc.close();
    }
}

