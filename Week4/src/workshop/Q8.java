package workshop;

public class Q8 {
    public static void main(String[] args) {

        try {
            int[] numbers = {10, 20, 30};

            try {
                int result = 10 / 0;
                System.out.println(result);
            }
            catch (ArithmeticException e) {
                System.out.println("Arithmetic Exception: Cannot divide by zero.");
            }

            System.out.println(numbers[5]);
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Exception: Invalid array index.");
        }

        System.out.println("Program completed.");
    }
}
