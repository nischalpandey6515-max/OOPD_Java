package workshop;

public class Q21 {
    public static void main(String[] args) {
        System.out.println("Opening file/resource...");

        try {
            int[] numbers = {1, 2, 3};
            System.out.println(numbers[5]);
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Operation failed: " + e.getMessage());
        }
        finally {
            System.out.println("Closing file/resource in finally block.");
        }
    }
}
