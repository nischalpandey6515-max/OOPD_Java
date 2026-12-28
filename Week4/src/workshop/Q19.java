package workshop;

import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Q19 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter an integer: ");
            int value = scanner.nextInt();
            System.out.println("You entered: " + value);
        }
        catch (InputMismatchException e) {
            System.out.println("Error: Please enter a valid integer.");
        }
        catch (NoSuchElementException e) {
            System.out.println("Error: No integer input was provided.");
        }
        finally {
            scanner.close();
        }
    }
}
