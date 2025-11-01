/**
 * Cheque.java
 * Represents a single Cheque object.
 */
public class Cheque {

    // Enum to define Cheque status, a strong OOPS practice
    public enum Status {
        PENDING, CLEARED, BOUNCED
    }

    private final String chequeNumber;
    private final String sourceAccountId;
    private final String payeeName;
    private final double amount;
    private Status status;

    public Cheque(String chequeNumber, String sourceAccountId, String payeeName, double amount) {
        this.chequeNumber = chequeNumber;
        this.sourceAccountId = sourceAccountId;
        this.payeeName = payeeName;
        this.amount = amount;
        this.status = Status.PENDING; // New cheques start as PENDING
    }

    // --- Getters and Setters ---
    public String getChequeNumber() {
        return chequeNumber;
    }

    public String getSourceAccountId() {
        return sourceAccountId;
    }

    public double getAmount() {
        return amount;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return String.format("CHQ #%s | Source: %s | Payee: %s | Amount: $%.2f | Status: %s",
                             chequeNumber, sourceAccountId, payeeName, amount, status);
    }
}
