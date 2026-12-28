package workshop;


public class Q3 {
    public static void main(String[] args) {

        // Complete Java Exception Hierarchy

        // Object
        //   |
        // Throwable
        //   |
        //   |------ Error
        //   |         |------ OutOfMemoryError
        //   |         |------ StackOverflowError
        //   |
        //   |------ Exception
        //             |
        //             |------ IOException (Checked Exception)
        //             |         |------ FileNotFoundException
        //             |
        //             |------ SQLException (Checked Exception)
        //             |
        //             |------ ClassNotFoundException
        //             |
        //             |------ RuntimeException (Unchecked Exception)
        //                       |------ ArithmeticException
        //                       |------ NullPointerException
        //                       |------ ArrayIndexOutOfBoundsException
        //                       |------ NumberFormatException

        // Example 1: ArithmeticException
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException handled");
        }

        // Example 2: NullPointerException
        try {
            String name = null;
            System.out.println(name.length());
        } catch (NullPointerException e) {
            System.out.println("NullPointerException handled");
        }

        // Example 3: ArrayIndexOutOfBoundsException
        try {
            int[] numbers = {10, 20, 30};
            System.out.println(numbers[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException handled");
        }

        // Example 4: NumberFormatException
        try {
            int number = Integer.parseInt("ABC");
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException handled");
        }

        System.out.println("Program completed successfully.");
    }
}
