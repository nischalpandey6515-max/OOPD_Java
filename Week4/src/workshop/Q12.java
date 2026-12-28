package workshop;


public class Q12 {

    static int show() {
        try {
            System.out.println("Inside try block.");
            return 10;
        }
        catch (Exception e) {
            System.out.println("Exception caught.");
            return 20;
        }
        finally {
            System.out.println("Finally block executed.");
        }
    }

    public static void main(String[] args) {
        int result = show();
        System.out.println("Returned value: " + result);
    }
}
