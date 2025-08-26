/**
 * Program Description: BankAccount class representing a bank account with transaction history.
 *
 * @author Young Min Kim
 * @version 1.0
 * @since 25 Aug 2025
 */
import java.util.ArrayList;
import java.util.Date;

public class BankAccount {
    // Data fields
    private int accountID = 0;
    private String customerName;
    protected double balance = 0.0;
    private double annualInterestRate = 0.0;
    private Date dateCreated;
    protected ArrayList<Transaction> transactions;

    /**
     * No-argument constructor creates default account.
     */
    public BankAccount() {
        this.customerName = "";
        this.dateCreated = new Date();
        this.transactions = new ArrayList<>();
    }

    /**
     * Constructor with specified name, ID, and initial balance.
     */
    public BankAccount(String name, int id, double balance) {
        this.customerName = name;
        this.accountID = id;
        this.balance = balance;
        this.dateCreated = new Date();
        this.transactions = new ArrayList<>();
    }

    // Accessors and Mutators
    public int getAccountID() { return accountID; }
    public void setAccountID(int accountID) { this.accountID = accountID; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String name) { this.customerName = name; }

    public double getBalance() { return balance; }

    public double getAnnualInterestRate() { return annualInterestRate; }
    public void setAnnualInterestRate(double rate) { this.annualInterestRate = rate; }

    public Date getDateCreated() { return dateCreated; }

    /**
     * Calculate monthly interest rate.
     */
    public double getMonthlyInterestRate() { return annualInterestRate / 12 / 100; }

    /**
     * Calculate monthly interest amount.
     */
    public double getMonthlyInterest() { return balance * getMonthlyInterestRate(); }

    /**
     * Deposit amount with description and record transaction.
     */
    public void deposit(double amount, String description) {
        balance += amount;
        transactions.add(new Transaction('D', amount, balance, description));
    }

    /**
     * Withdraw amount with description and record transaction.
     * Overridden in subclasses for rules.
     */
    public void withdraw(double amount, String description) {
        balance -= amount;
        transactions.add(new Transaction('W', amount, balance, description));
    }
}
