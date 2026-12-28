package workshop;


public class Q15 {

    static void method1() throws ArithmeticException {
        System.out.println(10 / 0);
    }

    static void method2() throws ArithmeticException {
        method1();
    }

    static void method3() throws ArithmeticException {
        method2();
    }

    public static void main(String[] args) {

        try {
            method3();
        }
        catch (ArithmeticException e) {
            System.out.println("Exception handled: " + e);
        }

        System.out.println("Program completed.");
    }
}
