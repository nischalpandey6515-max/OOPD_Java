package workshop;


public class Q1 {
    public static void main(String[] args) {

        // Demonstrating Exception
        try {
            int a = 10;
            int b = 0;
            int result = a / b;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Exception: " + e);
        }
        
        // Demonstrating Error
        try {
            recursiveMethod();
        } catch (StackOverflowError e) {
            System.out.println("Error: " + e);
        }
    }

    static void recursiveMethod() {
        recursiveMethod();
    }
}
