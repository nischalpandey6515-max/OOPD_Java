package workshop;

public class Q24 {
    static int divide(int numerator, int denominator) {
        if (denominator == 0) {
            throw new ArithmeticException("Denominator cannot be zero");
        }
        return numerator / denominator;
    }

    public static void main(String[] args) {
        int[] numeratorValues = {100, 50};

        for (int numerator : numeratorValues) {
            try {
                int result = divide(numerator, 0);
                System.out.println("Result: " + result);
            }
            catch (ArithmeticException e) {
                System.out.println("Calculation failed safely: " + e.getMessage());
                continue;
            }
            finally {
                System.out.println("Calculation attempt completed.");
            }
        }

        System.out.println("Program continues running after handled errors.");
    }
}
