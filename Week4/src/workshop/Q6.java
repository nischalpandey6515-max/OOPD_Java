package workshop;


import java.util.Scanner;
import java.util.InputMismatchException;

class NegativeNumberException extends Exception {
    public NegativeNumberException(String message) {
        super(message);
    }
}

public class Q6 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Enter a number: ");
            int number = input.nextInt();

            if (number < 0) {
                throw new NegativeNumberException("Negative number is not allowed.");
            }

            System.out.println("Number is: " + number);
        }
        catch (InputMismatchException e) {
            System.out.println("Exception: Please enter a valid integer.");
        }
        catch (NegativeNumberException e) {
            System.out.println("Exception: " + e.getMessage());
        }

        input.close();
    }
}

