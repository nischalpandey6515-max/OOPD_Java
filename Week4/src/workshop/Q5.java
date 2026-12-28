package workshop;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class Q5 {
    public static void main(String[] args) {

        // Checked Exception
        try (FileReader reader = new FileReader(new File("test.txt"))) {
            // Reading the file is demonstration only.
        }
        catch (IOException e) {
            System.out.println("Checked Exception: File not found.");
        }

        // Unchecked Exception
        try {
            int a = 10;
            int b = 0;

            int result = a / b;
            System.out.println(result);
        }
        catch (ArithmeticException e) {
            System.out.println("Unchecked Exception: Cannot divide by zero.");
        }

        System.out.println("Program completed.");
    }
}
