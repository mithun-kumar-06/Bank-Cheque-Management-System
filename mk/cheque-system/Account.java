import java.util.UUID;

/**
 * Account.java
 * Represents a single bank account, demonstrating Encapsulation.
 * Stores account details and handles balance operations.
 */
public class Account {
    private final String accountId; // Final to ensure ID cannot be changed (Immutability)
    private final String holderName;
    private double balance;

    public Account(String holderName, double initialBalance) {
        // Generate a unique ID for the account
        this.accountId = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.holderName = holderName;
        this.balance = initialBalance;
    }

    // --- Core Methods for Encapsulation ---

    /**
     * Attempts to withdraw an amount from the account.
     * @param amount The amount to withdraw.
     * @return true if withdrawal was successful, false otherwise (insufficient funds).
     */
    public boolean withdraw(double amount) {
        if (amount > 0 && this.balance >= amount) {
            this.balance -= amount;
            return true;
        }
        return false;
    }

    /**
     * Deposits an amount into the account.
     * @param amount The amount to deposit.
     */
    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
        }
    }

    // --- Getters ---
    public String getAccountId() {
        return accountId;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    @Override
    public String toString() {
        return String.format("Account ID: %s | Holder: %s | Balance: $%.2f",
                             accountId, holderName, balance);
    }
}
