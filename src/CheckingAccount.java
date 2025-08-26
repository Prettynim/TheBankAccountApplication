/**
 * Program Description: CheckingAccount subclass of BankAccount; $200 overdraft allowed.
 *
 * @author Young Min Kim
 * @version 1.0
 * @since 25 Aug 2025
 */
public class CheckingAccount extends BankAccount {
    private final double OVERDRAFT_LIMIT = 200.0;

    public CheckingAccount(String name, int id, double balance) {
        super(name, id, balance);
    }

    @Override
    public void withdraw(double amount, String description) {
        if (getBalance() + OVERDRAFT_LIMIT >= amount) {
            super.withdraw(amount, description);
        } else {
            System.out.println("Cannot withdraw. Exceeds overdraft limit of $200.");
        }
    }
}
