/**
 * Program Description: Transaction class represents a single deposit/withdrawal.
 *
 * @author Young Min Kim
 * @version 1.0
 * @since 25 Aug 2025
 */
import java.util.Date;

public class Transaction {
    private Date transactionDate;
    private char transactionType; // D for deposit, W for withdrawal
    private double amount;
    private double balanceAfter;
    private String description;

    public Transaction(char type, double amount, double balanceAfter, String description) {
        this.transactionDate = new Date();
        this.transactionType = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.description = description;
    }

    public char getTransactionType() { return transactionType; }
    public double getAmount() { return amount; }
    public double getBalanceAfter() { return balanceAfter; }
    public String getDescription() { return description; }
    public Date getTransactionDate() { return transactionDate; }
}
