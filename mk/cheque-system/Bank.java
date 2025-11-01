import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.util.UUID;

/**
 * Bank.java
 * Acts as the central service layer, demonstrating Abstraction.
 * Manages all accounts and the process of clearing cheques.
 */
public class Bank {
    // Stores accounts using a Map for quick lookup by ID (Abstraction/Data Hiding)
    private final Map<String, Account> accounts;
    // Stores all issued cheques
    private final List<Cheque> cheques;

    public Bank() {
        this.accounts = new HashMap<>();
        this.cheques = new ArrayList<>();
        // Seed some initial data for testing
        addAccount(new Account("Alice Johnson", 1500.00));
        addAccount(new Account("Bob Smith", 500.00));
    }

    // --- Account Management Methods ---

    public void addAccount(Account account) {
        accounts.put(account.getAccountId(), account);
        System.out.println("\n✅ New Account Created: " + account);
    }

    public Account getAccount(String accountId) {
        return accounts.get(accountId);
    }

    public void displayAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts registered.");
            return;
        }
        System.out.println("\n--- All Registered Accounts ---");
        for (Account acc : accounts.values()) {
            System.out.println(acc);
        }
        System.out.println("---------------------------------");
    }

    // --- Cheque Management Methods ---

    public void issueCheque(String sourceAccountId, String payeeName, double amount) {
        Account sourceAccount = getAccount(sourceAccountId);
        if (sourceAccount == null) {
            System.out.println("❌ Error: Source Account ID not found.");
            return;
        }

        if (amount <= 0) {
            System.out.println("❌ Error: Cheque amount must be positive.");
            return;
        }

        // Generate a unique, simple cheque number
        String chequeNum = UUID.randomUUID().toString().substring(0, 10).toLowerCase();
        Cheque newCheque = new Cheque(chequeNum, sourceAccountId, payeeName, amount);
        cheques.add(newCheque);
        System.out.println("\n✅ Cheque issued successfully!");
        System.out.println("   Details: " + newCheque);
    }

    /**
     * Core business logic: Clears a cheque, involving a balance check and status update.
     * @param chequeNumber The number of the cheque to clear.
     */
    public void clearCheque(String chequeNumber) {
        Cheque chequeToClear = cheques.stream()
                                      .filter(c -> c.getChequeNumber().equals(chequeNumber) && c.getStatus() == Cheque.Status.PENDING)
                                      .findFirst()
                                      .orElse(null);

        if (chequeToClear == null) {
            System.out.println("❌ Error: Cheque not found or already cleared/bounced.");
            return;
        }

        Account sourceAccount = getAccount(chequeToClear.getSourceAccountId());
        double amount = chequeToClear.getAmount();

        if (sourceAccount != null && sourceAccount.withdraw(amount)) {
            // Withdrawal successful (sufficient funds)
            chequeToClear.setStatus(Cheque.Status.CLEARED);
            System.out.println("\n--- Cheque Clearance SUCCESS ---");
            System.out.println("   Cheque: " + chequeToClear.getChequeNumber());
            System.out.println("   Amount: $" + amount);
            System.out.println("   New Balance for Account " + sourceAccount.getAccountId() + ": $" + sourceAccount.getBalance());
        } else {
            // Withdrawal failed (insufficient funds)
            chequeToClear.setStatus(Cheque.Status.BOUNCED);
            System.out.println("\n--- Cheque Clearance FAILED (BOUNCED) ---");
            System.out.println("   Cheque: " + chequeToClear.getChequeNumber());
            if (sourceAccount != null) {
                System.out.println("   Reason: Insufficient funds in Account " + sourceAccount.getAccountId() + " (Current Balance: $" + sourceAccount.getBalance() + ")");
            } else {
                System.out.println("   Reason: Source account not found.");
            }
        }
    }

    public void displayAllCheques() {
        if (cheques.isEmpty()) {
            System.out.println("No cheques have been issued yet.");
            return;
        }
        System.out.println("\n--- All Issued Cheques ---");
        for (Cheque chq : cheques) {
            System.out.println(chq);
        }
        System.out.println("--------------------------");
    }
}
