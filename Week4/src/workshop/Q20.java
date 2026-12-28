package workshop;

public class Q20 {
    public static void main(String[] args) {
        try {
            readConfig();
        }
        catch (Exception e) {
            System.out.println("Top-level error: " + e.getMessage());
            Throwable cause = e.getCause();
            if (cause != null) {
                System.out.println("Caused by: " + cause);
            }
        }
    }

    static void readConfig() throws Exception {
        try {
            int value = 10 / 0;
        }
        catch (ArithmeticException e) {
            throw new Exception("Unable to read configuration", e);
        }
    }
}
