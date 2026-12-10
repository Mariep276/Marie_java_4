
package utility;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Validator {
    private Scanner input = new Scanner(System.in);

    public Validator() {}

    // Input validation for warrior, weapon and armour creation
    public int validate(int min, int max) { // 1, 3
        int choice = 0;
        try {
            choice = input.nextInt(); // will throw an exception on a String input
            if(choice < min || choice > max) {
                System.out.printf("Enter a number from %d to %d%n", min, max);
                choice = 0;
            }
        }
        catch(InputMismatchException e) {
            choice = 0;
        }
        finally {
            input.nextLine(); // flushes the scanner
        }

        return choice;
    } // validate()
} // class