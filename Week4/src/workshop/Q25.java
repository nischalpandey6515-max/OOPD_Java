package workshop;

public class Q25 {
    static void throwExample(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("throw creates and throws an exception");
        }
    }

    static void throwsExample() throws java.io.IOException {
        throw new java.io.IOException("throws declares a checked exception");
    }

    public static void main(String[] args) {
        try {
            throwExample(-10);
        }
        catch (IllegalArgumentException e) {
            System.out.println("Caught from throw: " + e.getMessage());
        }

        try {
            throwsExample();
        }
        catch (java.io.IOException e) {
            System.out.println("Caught from throws: " + e.getMessage());
        }
    }
}
