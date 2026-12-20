class InvalidAccountException extends Exception {
    InvalidAccountException(String msg) { super(msg); }
}

class InsufficientBalanceException extends Exception {
    InsufficientBalanceException(String msg) { super(msg); }
}

class Customer {
    String name;
    double balance;

    Customer(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }
}

public class Q4a {
    // exception propagates to the caller (main)
    static void pay(Customer c, double amount)
            throws InvalidAccountException, InsufficientBalanceException {
        if (c == null)
            throw new InvalidAccountException("Customer account not found.");
        System.out.println("Name: " + c.name);
        if (c.balance < amount)
            throw new InsufficientBalanceException("Insufficient balance for payment.");
        c.balance -= amount;
        System.out.println("Payment successful!");
    }

    public static void main(String[] args) {
        Customer[] customers = {
            new Customer("Anika", 5000),
            null,                               // invalid account
            new Customer("Fahim", 200)
        };
        double amount = 1000;

        for (int i = 0; i < customers.length; i++) {
            System.out.println("Processing customer " + (i + 1) + ":");
            try {
                pay(customers[i], amount);
            } catch (InvalidAccountException e) {
                System.out.println("Error: " + e.getMessage() + " Skipping this customer.");
            } catch (InsufficientBalanceException e) {
                System.out.println("Exception caught: " + e.getMessage());
            } catch (Exception e) {             // built-in exception fallback
                System.out.println("Unexpected error: " + e);
            }
        }
    }
}
