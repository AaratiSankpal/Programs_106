package ProgramsJava.IntermediatePrograms;

import java.util.Scanner;

public class VowelConsonant {

  
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a character: ");
        char ch = Character.toLowerCase(sc.next().charAt(0));

        if (!Character.isLetter(ch)) {
            System.out.println("Not an alphabet character");
        } else if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
            System.out.println("Vowel");
        } else {
            System.out.println("Consonant");
        }
        sc.close();
    }
    
}
