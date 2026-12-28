package workshop;

public class Q23 {
    static class LowBalanceException extends Exception {
        public LowBalanceException(String message) {
            super(message);
        }
    }

    static class InvalidAmountException extends Exception {
        public InvalidAmountException(String message) {
            super(message);
        }
    }

    static void withdraw(double balance, double amount)
            throws LowBalanceException, InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Amount must be positive");
        }
        if (amount > balance) {
            throw new LowBalanceException("Insufficient balance");
        }
        System.out.println("Withdrawal successful");
    }

    public static void main(String[] args) {
        try {
            withdraw(1000, -50);
        }
        catch (LowBalanceException e) {
            System.out.println("Low balance error: " + e.getMessage());
        }
        catch (InvalidAmountException e) {
            System.out.println("Invalid amount: " + e.getMessage());
        }
    }
}
