package workshop;

public class Q17 {
    static class CustomCheckedException extends Exception {
        public CustomCheckedException(String message) {
            super(message);
        }
    }

    static class CustomUncheckedException extends RuntimeException {
        public CustomUncheckedException(String message) {
            super(message);
        }
    }

    static void checkedMethod() throws CustomCheckedException {
        throw new CustomCheckedException("This is a checked exception");
    }

    static void uncheckedMethod() {
        throw new CustomUncheckedException("This is an unchecked exception");
    }

    public static void main(String[] args) {
        try {
            checkedMethod();
        }
        catch (CustomCheckedException e) {
            System.out.println("Checked: " + e.getMessage());
        }

        try {
            uncheckedMethod();
        }
        catch (CustomUncheckedException e) {
            System.out.println("Unchecked: " + e.getMessage());
        }
    }
}
