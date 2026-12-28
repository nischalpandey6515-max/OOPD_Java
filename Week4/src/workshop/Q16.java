package workshop;

public class Q16 {
    public static void validate(int value) {
        try {
            if (value < 0) {
                throw new IllegalArgumentException("Negative value");
            }
        }
        catch (IllegalArgumentException e) {
            System.out.println("Rethrowing: " + e.getMessage());
            throw e;
        }
    }

    public static void main(String[] args) {
        try {
            validate(-5);
        }
        catch (IllegalArgumentException e) {
            System.out.println("Exception caught in main: " + e.getMessage());
        }
    }
}
